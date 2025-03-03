package client;

import java.util.Scanner;

public class ClientRunner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Client client = new Client(1, 8085);
        if (!client.authenticate(username, password)) {
            System.out.println("Authentication failed! Exiting...");
            return;
        }

        System.out.println("Authentication successful! You can now chat.");
        while (true) {
            System.out.print("You: ");
            String message = scanner.nextLine();
            if ("EXIT".equalsIgnoreCase(message)) {
                client.write("EXIT");
                System.out.println("Disconnected.");
                break;
            }
            client.write("MSG::" + message);
        }
        scanner.close();
    }
}
