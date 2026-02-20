package au.common;

import java.io.Serializable;

public class ResultMessage implements Serializable {
    private String winner;
    private double price;

    public ResultMessage(String winner, double price) {
        this.winner = winner;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Winner: " + winner + " | Với giá: " + price;
    }
}
