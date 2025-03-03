package client;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import utils.SocketMaster;

public class Client {
    private int uid;
    private Socket sock;
    private SocketMaster sockio;

    public Client(int uid, int port) {
        this.uid = uid;
        try {
            this.sock = new Socket("localhost", port);
            this.sockio = new SocketMaster(sock);
        } catch (UnknownHostException e) {
            System.out.println("Unknown host: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error connecting to server: " + e.getMessage());
        }
    }

    public boolean authenticate(String username, String password) {
        try {
            if (sockio == null) {
                System.out.println("Connection error.");
                return false;
            }
            sockio.write("AUTH::USER:" + username + ";PASS:" + password);
            String response = sockio.read();
            if ("RAUTH::true".equals(response)) {
                System.out.println("Authentication successful!");
                String welcomeMessage = sockio.read(); // Read the welcome message
                System.out.println(welcomeMessage);
                return true;
            } else {
                System.out.println("Authentication failed.");
                return false;
            }
        } catch (IOException e) {
            System.out.println("Authentication error: " + e.getMessage());
            return false;
        }
    }

    public void write(String message) {
        try {
            if (sockio != null) sockio.write(message);
        } catch (IOException e) {
            System.out.println("Error writing message: " + e.getMessage());
        }
    }

    public String read() {
        try {
            if (sockio != null) return sockio.read();
        } catch (IOException e) {
            System.out.println("Error reading message: " + e.getMessage());
        }
        return "NONE";
    }
}
