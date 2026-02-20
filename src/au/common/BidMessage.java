package au.common;

import java.io.Serializable;

public class BidMessage implements Serializable {
    private String bidderName;
    private double bidPrice;

    public BidMessage(String bidderName, double bidPrice) {
        this.bidderName = bidderName;
        this.bidPrice = bidPrice;
    }

    public String getBidderName() {
        return bidderName;
    }

    public double getBidPrice() {
        return bidPrice;
    }
}
