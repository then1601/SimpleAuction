package au.common;

import java.io.Serializable;

public class Item implements Serializable {

    private String name;
    private double startPrice;

    public Item(String name, double startPrice) {
        this.name = name;
        this.startPrice = startPrice;
    }

    public String getName() {
        return name;
    }

    public double getStartPrice() {
        return startPrice;
    }

    @Override
    public String toString() {
        return name + " | Giá khởi đầu: " + startPrice;
    }
}
