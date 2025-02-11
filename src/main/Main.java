/**
 * 
 */
package main;

import server.Server;

/**
 * 
 */
public class Main {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		Server server = new Server(9091);
		server.start();
		server.stop();

	}

}
