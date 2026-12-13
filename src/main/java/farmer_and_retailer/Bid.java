package farmer_and_retailer;

import java.util.LinkedHashMap;
import java.util.Map;

public class Bid {

    public enum Status {
        OPEN, CLOSED
    }

    private int bidId;
    private int farmerId;
    private Product product;
    private String timeFrame;
    private int basePrice;
    private Status currentStatus = Status.OPEN;
    // retailer -> offered price
    private final Map<Retailer, Integer> retailerPriceMap = new LinkedHashMap<>();

    public Bid() {
    }

    public Bid(int bidId, int farmerId, Product product, String timeFrame, int basePrice) {
        this.bidId = bidId;
        this.farmerId = farmerId;
        this.product = product;
        this.timeFrame = timeFrame;
        this.basePrice = basePrice;
    }

    public int getBidId() {
        return bidId;
    }

    public void setBidId(int bidId) {
        this.bidId = bidId;
    }

    public int getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getTimeFrame() {
        return timeFrame;
    }

    public void setTimeFrame(String timeFrame) {
        this.timeFrame = timeFrame;
    }

    public int getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(int basePrice) {
        this.basePrice = basePrice;
    }

    public Status getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(Status currentStatus) {
        this.currentStatus = currentStatus;
    }

    public Map<Retailer, Integer> getRetailerPriceMap() {
        return retailerPriceMap;
    }

    public boolean isOpen() {
        return currentStatus == Status.OPEN;
    }

    /** Records an offer from a retailer. Returns false if the offer is not valid. */
    public boolean placeOffer(Retailer retailer, int price) {
        if (!isOpen() || price < basePrice) {
            return false;
        }
        retailerPriceMap.put(retailer, price);
        return true;
    }

    /** Returns the retailer with the highest offer, or null when there are no offers. */
    public Retailer getBestRetailer() {
        Retailer best = null;
        int bestPrice = -1;
        for (Map.Entry<Retailer, Integer> e : retailerPriceMap.entrySet()) {
            if (e.getValue() > bestPrice) {
                best = e.getKey();
                bestPrice = e.getValue();
            }
        }
        return best;
    }

    @Override
    public String toString() {
        return "Bid #" + bidId + " | " + product.getName() + " " + product.getQuantity()
                + " kg | base price: " + basePrice + " | time frame: " + timeFrame
                + " | " + currentStatus;
    }
}
