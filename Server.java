package socket;

import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server running...");

        while (true) {
            Socket socket = server.accept();

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(
                            socket.getOutputStream(), true);

                    clients.add(out);

                    String msg;
                    while ((msg = in.readLine()) != null) {
                        for (PrintWriter client : clients) {
                            client.println(msg);
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}