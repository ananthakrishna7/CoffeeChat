package server;

import java.io.*;
import java.net.*;
import java.util.Scanner;

import utils.FileMaster;
import utils.SocketMaster;

public class Server {
	
	private int port;
	private ServerSocket serverSocket;
	
	public Server(int port){
		this.port = port;
//		FileMaster filer = new FileMaster("Users.csv");
//		// username, password; can encrypt
//		filer.create();
//		filer.write("jon,deer"); // test user
//		filer.write("jane,doe");
//		filer.close();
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
//			System.out.println(clientSocket == null);
			String uname = this.validateUser(clientSocket);
			if ( uname != null)
			{
			User user = new User(clientSocket, uname);
			user.start();
			}
			else {
				clientSocket.close();
			}
		} catch (IOException e)
		{
			e.printStackTrace();
		}
		
	}
	// TODO test and correct this function
	private String validateUser(Socket sock) throws IOException {
		SocketMaster clientio = new SocketMaster(sock);
		String validation = clientio.read();
		if (validation == null)return null;
		// message format --> {TYPE}::{FIELD}:{name};\n<--newline terminator
		// AUTH::USER:username;PASS:password\n --> OKAY LET US AGREE AUTH MSG ALWAYS HAS USER;PASS FORMAT
		// TODO encryption
		String type = validation.split("::")[0];
		if (!type.equals("AUTH")) {
			System.out.print(type);
			System.out.println("validation::REJECTED");
			clientio.write("REJECTED");
			return null;
		}
		String message = validation.split("::")[1];
		String[] fields = message.split(";");
		File file = new File("Users.csv");
		Scanner filer = new Scanner(file);
		String rec = "";
		while (true)
		{
			if (!filer.hasNext())
				break;
			rec = filer.nextLine();
			System.out.println(rec);
			
			String u = rec.split(",")[0];
			if (!u.equals(fields[0]))
				continue;
			String p = rec.split(",")[1];
			if (!p.equals(fields[1]))
			{
				clientio.write("RAUTH::false"); // reply for auth
				clientio.close();
				return null;
			}
			clientio.write("RAUTH::true");
			return u;
		}
		filer.close();
		clientio.write("RAUTH::false"); // reply for auth

		System.out.println("REJECTED outside if blocks");

		return null;
	}
	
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
