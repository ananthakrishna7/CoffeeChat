package client;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

import utils.SocketMaster;

public class Client {
	private int uid;
	private Socket sock;
	private SocketMaster sockio;
	
	Client(int uid, int sockno){
		this.uid = uid;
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
