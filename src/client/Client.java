package client;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import utils.SocketMaster;

public class Client {
	private String name;
	private String password;
	private Socket sock;
	private SocketMaster sockio;

	Client(int sockno, String name, String password) {
		this.name = name;
		this.password = password;
		try {
			this.sock = new Socket("localhost", sockno);
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			this.sockio = new SocketMaster(sock);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public boolean chatSelect(String chat) {

		write("CHAT::" + chat);
		String message = read();
		if (!message.equals("RCHAT::true")) {
			System.out.println("Chat not found.");
			return false;
		} else {
			System.out.println("Chat found.");
			return true;
		}

	}

	public boolean sendMessage(String message) {
		write("MSG::" + message);
		String response = read();
		if (!response.equals("ERR::Not Understood")) {
			System.out.println("Message sent.");
			return true;
		} else {
			System.out.println("Message not sent.");
			return false;
		}
	}

	public void recv(String msgs) {
		write("GET::" + msgs);
		String response = read();
		while (!response.equals("DONE::GOT Request")) {
			System.out.println(response);
			response = read();
		}
		// System.out.println("All messages received.");
	}

	public void recvAll() {
		write("GET::");
		String response = read();
		while (!response.equals("DONE::GOT Request")) {
			System.out.println(response);
			response = read();
		}
		System.out.println("All messages received.");
	}

	public void logout() { // needs testing
		write("EXIT::");
		this.sockio.close();
	}

	public boolean login() {
		write("AUTH::" + this.name + ";" + this.password);
		String response = read();
		if (response.equals("RAUTH::true")) {
			System.out.println("Login successful.");
			return true;
		} else {
			System.out.println("Login failed.");
			return false;
		}
	}

	public void write(String message) {
		try {
			this.sockio.write(message);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public String read() {
		try {
			return this.sockio.read();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "NONE";
		}
	}
}
