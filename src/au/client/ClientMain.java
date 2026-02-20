package au.client;

import java.util.Scanner;

public class ClientMain {
    public static void main(String[] args) throws Exception {
    	Scanner sc = new Scanner(System.in);
        System.out.print("Tên: ");
        String name = sc.nextLine();
        AuctionClient client = new AuctionClient("localhost", 5555, name);
        client.openConnection();
    }
}

