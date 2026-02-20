package au.common;

import java.io.Serializable;

public class PriceUpdateMessage implements Serializable {
    private String bidder;
    private double price;

    public PriceUpdateMessage(String bidder, double price) {
        this.bidder = bidder;
        this.price = price;
    }

    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Giá cao nhất hiện tại: " + price + " của " + bidder;
    }
}

