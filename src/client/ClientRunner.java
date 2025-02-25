package client;

public class ClientRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Client client = new Client(1, 8083);
		while (true) {
			client.write("Hello");
			client.read();	
		}
		
	}

}
