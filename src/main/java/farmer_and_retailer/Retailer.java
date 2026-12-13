package farmer_and_retailer;

import java.util.ArrayList;
import java.util.List;

public class Retailer {
    private int retailerId;
    private String name;
    private String location;
    private int rating;
    private final List<Product> inventory = new ArrayList<>();
    private final List<Bid> placedBids = new ArrayList<>();
    private final List<Transactions> transactionHistory = new ArrayList<>();

    public Retailer() {
    }

    public Retailer(int retailerId, String name, String location) {
        this.retailerId = retailerId;
        this.name = name;
        this.location = location;
    }

    public int getRetailerId() {
        return retailerId;
    }

    public void setRetailerId(int retailerId) {
        this.retailerId = retailerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public List<Product> getInventory() {
        return inventory;
    }

    public List<Bid> getPlacedBids() {
        return placedBids;
    }

    public List<Transactions> getTransactionHistory() {
        return transactionHistory;
    }
}
