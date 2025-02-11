package server;

import java.io.*;
import java.net.*;

import utils.SocketMaster;

public class Server {
	
	private int port;
	private ServerSocket serverSocket;
	
	public Server(int port){
		this.port = port;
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
			if (this.validateUser(clientSocket))
			{
			User user = new User(clientSocket);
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
	
	private boolean validateUser(Socket sock) throws IOException {
		SocketMaster clientio = new SocketMaster(sock);
		String validation = clientio.read();
		// message format --> {TYPE}::{FIELD}:{name};\n<--newline terminator
		// AUTH::USER:username;PASS:password\n
		// TODO encryption
		String type = validation.split("::")[0];
		if (type != "AUTH")
			return false;
		String message = validation.split("::")[1];
		String[] fields = message.split(";");
		// and so on.. validate it.
		
		return false;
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
