package client;

public class ClientRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Client client = new Client(8085, "jon", "deer");
		client.login();
		client.chatSelect("chat1.chat");
		client.sendMessage("Test  2");
		client.recvAll();
	}

}
