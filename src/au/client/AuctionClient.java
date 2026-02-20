package au.client;

import au.common.*;
import ocsf.client.AbstractClient;
import java.util.Scanner;

public class AuctionClient extends AbstractClient {

    private String name;
    private double currentPrice;

    public AuctionClient(String host, int port, String name) {
        super(host, port);
        this.name = name;
    }

    @Override
    protected void handleMessageFromServer(Object msg) {

        if (msg instanceof Item) {

            Item item = (Item) msg;
            currentPrice = item.getStartPrice();

            System.out.println("Auction started!");
            System.out.println(item);

            startBidding();
        }

        else if (msg instanceof PriceUpdateMessage) {

            PriceUpdateMessage update = (PriceUpdateMessage) msg;

            currentPrice = update.getPrice();

            System.out.println(update);
        }

        else if (msg instanceof ResultMessage) {

            System.out.println(msg);
            System.out.println("Auction ended.");
            System.exit(0);
        }

        else if (msg instanceof String) {

            System.out.println(msg);
        }
    }
    private void startBidding() {

        new Thread(() -> {

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.print("Nhập giá (> " + currentPrice + "): ");
                double price = sc.nextDouble();

                try {
                    sendToServer(new BidMessage(name, price));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        }).start();
    }

}
