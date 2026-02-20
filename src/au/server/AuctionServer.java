package au.server;

import au.common.*;
import ocsf.server.AbstractServer;
import ocsf.server.ConnectionToClient;

public class AuctionServer extends AbstractServer {

    private Item item;
    private double highestBid;
    private String highestBidder;

    public AuctionServer(int port) {
        super(port);

        item = new Item("Laptop", 1000);
        highestBid = item.getStartPrice();
        highestBidder = "No one";
    }

    @Override
    protected void serverStarted() {
        System.out.println("Server started");
        System.out.println("Item: " + item);
    }

    @Override
    protected void clientConnected(ConnectionToClient client) {
        try {
            client.sendToClient(item);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected synchronized void handleMessageFromClient(
            Object msg, ConnectionToClient client) {

        if (msg instanceof BidMessage) {

            BidMessage bid = (BidMessage) msg;

            System.out.println("Đã nhận: "
                    + bid.getBidPrice() + " từ "
                    + bid.getBidderName());

            if (bid.getBidPrice() > highestBid) {

                highestBid = bid.getBidPrice();
                highestBidder = bid.getBidderName();

                try {
                    sendToAllClients(
                        new PriceUpdateMessage(
                                highestBidder,
                                highestBid));
                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else {
                try {
                    client.sendToClient("Hãy nâng giá");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void endAuction() {
        try {
            sendToAllClients(
                    new ResultMessage(highestBidder, highestBid));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
