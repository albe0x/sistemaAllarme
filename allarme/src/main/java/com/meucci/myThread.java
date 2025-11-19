package com.meucci;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class myThread extends Thread {
    Socket s;
    BufferedReader in;
    PrintWriter out;

    public myThread(Socket s) {
        super();
        this.s = s;
        try {
            in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            out = new PrintWriter(s.getOutputStream(), true);
        } catch (Exception e) {
            System.out.println("problemi");
        }
    }

    @Override
    public void run() {
        while (true) {
            String input = "";
            try {
            input = in.readLine();
            } catch (Exception e) {
                System.out.println("problemi");
            }
            comandi(input);
        }
    }

    public synchronized void comandi(String input) {
        String[] parts = input.split(" ", 3);
        if (Main.pin.equals(parts[0]) && parts.length >= 2) {
            switch (parts[1]) {
                case "g":
                    if (Main.isOn) {
                        out.println("ALREADY");
                    } else {
                        if (parts.length == 3 && Main.allZones.contains(parts[2])) {
                            Main.isOn = true;
                            out.println("ON");
                            Main.zona = parts[2];
                        } else {
                            out.println("ERROR");
                        }
                    }
                    break;
                case "STATUS":
                    out.println(Main.isOn ? ("ON " + Main.zona) : "OFF");
                    break;
                case "DIS":
                    out.println("OFF");
                    Main.isOn = false;
                    break;
                case "SETPIN":
                    if (!Main.isOn) {
                        Main.pin = parts[2];
                        out.println("OK");
                    } else {
                        out.println("ERROR");
                    }
                default:
                    out.println("ERROR");
                    break;
            }
        } else {
            out.println("ERROR");
        }
    }

    public int userRole(String user){
        String p = Main.pins.get("user");
        if (p == null){
            return 0;
        }
        if (p == "user"){
            return 1;
        }
        if (p == "admin"){
            return 2;
        }
        return 3;
    }

}
