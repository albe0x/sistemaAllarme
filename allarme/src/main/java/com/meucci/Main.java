package com.meucci;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

//asdf install java openjdk-21
public class Main {
    static String pin = "12345";
    static boolean isOn = false;
    static String allZones = "ABCDEFG";
    static String zona = "";
    static HashMap<String, String> pins = new HashMap<>();


    public static void main(String[] args) throws IOException {
        pins.put("12345", "user");
        pins.put("00000", "admin");

        ServerSocket ss = new ServerSocket(3000);
        while (true) {
            Socket s = ss.accept();
            new myThread(s).start();
        }
    }

}