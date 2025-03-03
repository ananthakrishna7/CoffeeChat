package utils;

import java.io.*;
import java.net.Socket;

public class SocketMaster {
	private BufferedReader reader;
	private PrintWriter writer;
	
	public SocketMaster(Socket sock) throws IOException {
		this.reader = new BufferedReader(new InputStreamReader(sock.getInputStream()));
		this.writer = new PrintWriter(sock.getOutputStream(), true);
	}
	
	public String read() throws IOException
	{
		return this.reader.readLine();
	}
	
	public void write(String message) throws IOException
	{
		this.writer.println(message);
	}
	public void close() {
		try {
			this.reader.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.writer.close();
	}
}
