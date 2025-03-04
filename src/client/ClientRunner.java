package client;

import java.util.Scanner;

public class ClientRunner {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.print("Enter username: ");
		String uname = in.nextLine();
		System.out.print("Enter password: ");
		String pass = in.nextLine();
		Client client = new Client(8085, uname, pass);
		if (client.login()) {
			System.out.print("Enter chat name: ");
			String chat = in.nextLine();
			if (client.chatSelect("chat1.chat")) {
				client.recvAll();
				int tick = 0;
				while (true) {
					System.out.print("Message(`Enter` is send; `EXIT::` to exit): ");
					String message = in.nextLine();
					if (message.equals("EXIT::")) {
						client.logout();
						break;
					}
					client.sendMessage(message);
					client.recv("2");
					tick++;
					if (tick == 4) {
						client.recvAll();
						tick = 0;
					}
				}
			}
		}

	}

}
