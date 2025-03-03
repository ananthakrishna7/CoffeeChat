package server;

import java.io.*;
import java.net.*;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import utils.SocketMaster;

public class User extends Thread {
    private Socket sock;
    private SocketMaster sockio;
    private String name;

    public User(Socket sock, String name) {
        this.name = name;
        this.sock = sock;
        try {
            this.sockio = new SocketMaster(sock);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        mainLoop();
    }

    public void mainLoop() {
        while (true) {
            try {
                String message = this.sockio.read();
                if (message == null) break;
                String[] parts = message.split("::");

                File file = new File("chat.log");
                file.createNewFile();
                FileOutputStream fsw = new FileOutputStream(file, true);
                FileChannel chw = fsw.getChannel();
                FileLock lock = chw.lock();

                if ("MSG".equals(parts[0])) {
                    fsw.write((this.name + ": " + parts[1] + "\n").getBytes());
                } else if ("EXIT".equals(parts[0])) {
                    System.out.println(this.name + " is exiting...");
                    this.sockio.close();
                    this.sock.close();
                    fsw.close();
                    break;
                } else {
                    sockio.write("ERR::Not Understood");
                }
                lock.release();
                fsw.close();
            } catch (IOException e) {
                System.out.println("User connection lost: " + e.getMessage());
                break;
            }
        }
    }
}
