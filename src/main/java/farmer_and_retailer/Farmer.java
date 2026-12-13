package farmer_and_retailer;

import java.util.ArrayList;
import java.util.List;

public class Farmer {
    private int farmerId;
    private String name;
    private String address;
    private int rating;
    private Season seasonObj;
    private final List<Product> productList = new ArrayList<>();
    private final List<String> feedbacks = new ArrayList<>();
    private final List<Transactions> transactionHistory = new ArrayList<>();
    private final List<Bid> currentBids = new ArrayList<>();

    public Farmer() {
    }

    public Farmer(int farmerId, String name, String address) {
        this.farmerId = farmerId;
        this.name = name;
        this.address = address;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Season getSeasonObj() {
        return seasonObj;
    }

    public void setSeasonObj(Season seasonObj) {
        this.seasonObj = seasonObj;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public List<String> getFeedbacks() {
        return feedbacks;
    }

    public List<Transactions> getTransactionHistory() {
        return transactionHistory;
    }

    public List<Bid> getCurrentBids() {
        return currentBids;
    }

    public void addProduct(Product obj) {
        productList.add(obj);
    }

    public void displayRetailers(List<Retailer> retailers) {
        if (retailers.isEmpty()) {
            System.out.println("Sorry, no retailers are registered yet.");
            return;
        }
        System.out.println("Retailers available are:");
        for (Retailer obj : retailers) {
            System.out.println("  #" + obj.getRetailerId() + " Name- " + obj.getName()
                    + " Location- " + obj.getLocation());
        }
    }

    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("You have not added any products yet.");
            return;
        }
        for (Product obj : productList) {
            System.out.println("  " + obj);
        }
    }
}
