package server;

<<<<<<< HEAD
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
=======
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Scanner;

import utils.SocketMaster;

public class User extends Thread {
  // static private int id=0;
  // static void setID() {id++;}
  private Socket sock;
  private SocketMaster sockio;
  private String name;

  public User(Socket sock, String name) {
    // setID();
    this.name = name;
    System.out.printf("User %s is here.\n", name); // TODO replicated usernames/user logins not handled yet
    this.sock = sock;

    try {
      this.sockio = new SocketMaster(sock);
    } catch (IOException e) {
      e.printStackTrace();
    }

  }

  public void run() {
//    testIO();
     mainLoop();
  }

  private void testIO() {
    String message = "";
    do {

      try {
        message = this.sockio.read();
        System.out.println("Client says: " + message);
        this.sockio.write("OII dont runn");
      } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      }
    } while (message != null);
  }

  public void checkNewMessage() {
    // using trylock() before this.
    // TODO check for new message on file. If exists, send something back
  }

  public void mainLoop() {
	// chat selection
	String chat = "";
	while(chat.isBlank())
	{
		try {
			String val = this.sockio.read();
			if (val == null)
				{
				this.sockio.write("RCHAT::false");
				continue;
				}
			String[] ps = val.split("::");
			if (ps[0].equals("CHAT")) {
				chat = ps[1];
				File file = new File("chats.data");
				Scanner filer = new Scanner(file);
				String rec = "";
				boolean exists = false;
				while(filer.hasNext()) {
					rec = filer.nextLine();
					if (chat.equals(rec)) {
						exists = true;
						break;
					}
				}
				if (!exists)
				{
					chat = "";
					this.sockio.write("RCHAT::false");
				}
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	try {
		this.sockio.write("RAUTH::true");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
    while (true) {
		try {
			String message = this.sockio.read();
			String[] parts = message.split("::");
			File file = new File(chat); // selected chat is loaded.
			try {
				file.createNewFile();
			} catch (IOException e) {
				System.out.println("File Exists!");
			}
			FileOutputStream fsw = new FileOutputStream(file, true); // append
			FileChannel chw = fsw.getChannel();
			if (parts[0].equals("MSG")) {

				// FileOutputStream fso = new FileOutputStream("data/summy.chat"); // no idea if
				// this will work
				// FileChannel chr = fso.getChannel();
				FileLock lock = chw.lock();
				fsw.write((this.name + ": " + parts[1] + "\n").getBytes());
				lock.release();

			} else if (parts[0].equals("EXIT")) {
				System.out.println(this.name + " is exiting...");
				this.sockio.close();
				this.sock.close();
				fsw.close();
				break;

			} else {
				sockio.write("ERR::Not Understood");
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
    this.interrupt();
    // TODO make this the main running loop in User threads
  }
>>>>>>> f4c61290c3f809e43ccb0c96778a7cfe63e604f7
}
