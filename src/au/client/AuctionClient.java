package au.client;

import au.common.*;
import ocsf.client.AbstractClient;
import java.util.Scanner;

public class AuctionClient extends AbstractClient {

    private String name;

    public AuctionClient(String host, int port, String name) {
        super(host, port);
        this.name = name;
    }

    @Override
    protected void handleMessageFromServer(Object msg) {

        if (msg instanceof Item) {
            Item item = (Item) msg;
            System.out.println("Vật phẩm được đấu giá: " + item);

            Scanner sc = new Scanner(System.in);
            System.out.print("Nhập số tiền: ");
            double price = sc.nextDouble();

            try {
                sendToServer(new BidMessage(name, price));
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (msg instanceof ResultMessage) {
            System.out.println(msg);
        }
    }
}
