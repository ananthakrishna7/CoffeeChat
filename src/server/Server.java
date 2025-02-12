package server;

import java.io.*;
import java.net.*;

import utils.FileMaster;
import utils.SocketMaster;

public class Server {
	
	private int port;
	private ServerSocket serverSocket;
	
	public Server(int port){
		this.port = port;
		FileMaster filer = new FileMaster("Users.csv");
		// username, password; can encrypt
		filer.create();
		filer.write("jon,deer"); // test user
		filer.write("jane,doe");
		filer.close();
		System.out.println("Server Initialized!");
	}
	
	public void start()
	{
		System.out.println("Starting Server...");
		this.listen(this.port);
		while (true)
			{
			this.accept();
			}
	}
	
	public void stop() {
		this.close();
		System.out.println("Server stopped.");
	}
	
	private void listen(int port)
	{
		try {
			serverSocket = new ServerSocket(port);
			System.out.printf("Listening on port %d...\n", port);
		} catch (IOException e)
		{
			System.out.println("Cannot listen!");
			e.printStackTrace();
		}
	}
	
	private void accept() {
		try {
			Socket clientSocket = serverSocket.accept();
			System.out.println(clientSocket == null);
//			if (this.validateUser(clientSocket))
//			{
			User user = new User(clientSocket);
			user.start();
//			}
//			else {
//				clientSocket.close();
//			}
		} catch (IOException e)
		{
			e.printStackTrace();
		}
		
	}
	// TODO test and correct this function
//	private boolean validateUser(Socket sock) throws IOException {
//		SocketMaster clientio = new SocketMaster(sock);
//		String validation = clientio.read();
//		if (validation == null)return false;
//		// message format --> {TYPE}::{FIELD}:{name};\n<--newline terminator
//		// AUTH::USER:username;PASS:password\n --> OKAY LET US AGREE AUTH MSG ALWAYS HAS USER;PASS FORMAT
//		// TODO encryption
//		String type = validation.split("::")[0];
//		if (type != "AUTH")
//			return false;
//		String message = validation.split("::")[1];
//		String[] fields = message.split(";");
//		FileMaster filer = new FileMaster("Users.csv");
//		String rec = filer.read();
//		while (rec != "STOP")
//		{
//			String u = rec.split(",")[0];
//			if (u != fields[0])
//				continue;
//			String p = rec.split(",")[1];
//			if (p != fields[1])
//			{
//				clientio.write("RAUTH::false"); // reply for auth
//				clientio.close();
//				return false;
//			}
//			clientio.write("RAUTH::true");
//			return true;
//		}
//		
//		return false;
//	}
	
	private void close() {
		try {
			serverSocket.close();
			System.out.println("Server socket Closed.");
		} catch (IOException e)
		{
			System.out.println("Cannot close socket!");
			e.printStackTrace();
		}
	}
	
}
