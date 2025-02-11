package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import utils.SocketMaster;

public class User extends Thread{
	static private int id=0;
	static void setID() {id++;}
	private Socket sock;
	private SocketMaster sockio;
	public User(Socket sock)
	{
		setID();
		System.out.printf("User %d is here.\n", id);
		this.sock = sock;
		
		try {
			this.sockio = new SocketMaster(sock);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public void run()
	{		
		testIO();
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
		} while(message != null);
	}
}
