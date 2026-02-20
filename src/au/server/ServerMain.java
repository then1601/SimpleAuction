package au.server;

public class ServerMain {
    public static void main(String[] args) throws Exception {
        AuctionServer server = new AuctionServer(5555);
        server.listen();

        Thread.sleep(60000);
        server.endAuction();
    }
}

