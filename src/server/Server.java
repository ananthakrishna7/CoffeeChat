package server;

import java.io.*;
import java.net.*;
import java.util.Scanner;
import utils.SocketMaster;

public class Server {
    private int port;
    private ServerSocket serverSocket;

    public Server(int port) {
        this.port = port;
        System.out.println("Server Initialized!");
    }

    public void start() {
        System.out.println("Starting Server...");
        listen(this.port);
        while (true) {
            accept();
        }
    }

    public void stop() {
        close();
        System.out.println("Server stopped.");
    }

    private void listen(int port) {
        try {
            serverSocket = new ServerSocket(port);
            System.out.printf("Listening on port %d...\n", port);
        } catch (IOException e) {
            System.out.println("Cannot listen!");
            e.printStackTrace();
        }
    }

    private void accept() {
        try {
            Socket clientSocket = serverSocket.accept();
            String username = validateUser(clientSocket);
            if (username != null) {
                System.out.println(username + " authenticated and joined the chat.");
                SocketMaster clientio = new SocketMaster(clientSocket);
                clientio.write("Welcome " + username + "! You are now connected.");
                User user = new User(clientSocket, username);
                user.start();
            } else {
                clientSocket.close();
            }
        } catch (IOException e) {
            System.out.println("Error accepting connection: " + e.getMessage());
        }
    }

    private String validateUser(Socket sock) throws IOException {
        SocketMaster clientio = new SocketMaster(sock);
        String validation = clientio.read();
        if (validation == null) return null;

        if (!validation.startsWith("AUTH::USER:")) {
            clientio.write("REJECTED");
            return null;
        }

        String[] parts = validation.replace("AUTH::USER:", "").split(";PASS:");
        if (parts.length != 2) {
            clientio.write("RAUTH::false");
            return null;
        }

        String username = parts[0];
        String password = parts[1];

        File file = new File("Users.csv");
        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            String[] userPass = scanner.nextLine().split(",");
            if (userPass.length == 2 && userPass[0].equals(username) && userPass[1].equals(password)) {
                scanner.close();
                clientio.write("RAUTH::true");
                return username;
            }
        }
        scanner.close();
        clientio.write("RAUTH::false");
        return null;
    }

    private void close() {
        try {
            serverSocket.close();
            System.out.println("Server socket Closed.");
        } catch (IOException e) {
            System.out.println("Cannot close socket!");
            e.printStackTrace();
        }
    }
}
