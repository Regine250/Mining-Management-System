package socket;

import java.io.*;
import java.net.*;

public class Client {
    public static void startChat() {
        try {
            Socket socket = new Socket("localhost", 5000);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (Exception e) {}
            }).start();

            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            String input;
            while ((input = keyboard.readLine()) != null) {
                out.println(input);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}