package server;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import utils.SocketMaster;

public class User extends Thread{
//	static private int id=0;
//	static void setID() {id++;}
	private Socket sock;
	private SocketMaster sockio;
	private String name;
	public User(Socket sock, String name)
	{
//		setID();
		this.name = name;
		System.out.printf("User %s is here.\n", name); // TODO replicated usernames/user logins not handled yet
		this.sock = sock;
		
		try {
			this.sockio = new SocketMaster(sock);
		} catch (IOException e) {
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
	
	public void checkNewMessage()
	{
		// using trylock() before this.
		// TODO check for new message on file. If exists, send something back
	}
	
	public void mainLoop()
	{
		// TODO keep receiving messages from actual user
		// TODO make this the main running loop in User threads
	}
}
