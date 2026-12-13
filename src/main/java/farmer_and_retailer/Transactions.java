package farmer_and_retailer;

public class Transactions {
    private int farmerId;
    private int retailerId;
    private int biddingId;
    private int amount;

    public Transactions() {
    }

    public Transactions(int farmerId, int retailerId, int biddingId, int amount) {
        this.farmerId = farmerId;
        this.retailerId = retailerId;
        this.biddingId = biddingId;
        this.amount = amount;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public int getRetailerId() {
        return retailerId;
    }

    public void setRetailerId(int retailerId) {
        this.retailerId = retailerId;
    }

    public int getBiddingId() {
        return biddingId;
    }

    public void setBiddingId(int biddingId) {
        this.biddingId = biddingId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Bid #" + biddingId + " | Farmer #" + farmerId + " <-> Retailer #" + retailerId
                + " | Amount: " + amount;
    }
}
