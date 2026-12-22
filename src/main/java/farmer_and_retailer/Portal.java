1package farmer_and_retailer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Portal {

    private static int farmerCount = 1;
    private static int retailerCount = 1;
    private static int productCount = 1;
    private static int bidCount = 1;

    private static final List<Farmer> farmerList = new ArrayList<>();
    private static final List<Retailer> retailerList = new ArrayList<>();
    private static final List<Bid> allBids = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Farmer & Retailer Portal ===");
        boolean running = true;
        while (running) {
            System.out.println("\nEnter the user type:");
            System.out.println("  1. Farmer");
            System.out.println("  2. Retailer");
            System.out.println("  0. Exit");
            int type = readInt(sc, "Choice: ");
            switch (type) {
                case 1:
                    farmerUtil(sc);
                    break;
                case 2:
                    retailerUtil(sc);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Incorrect choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    // ---------------------------------------------------------------- Farmer

    private static void farmerUtil(Scanner sc) {
        System.out.println("\nPlease choose your type: 1. Existing user  2. New user");
        int userType = readInt(sc, "Choice: ");
        Farmer farmer;
        if (userType == 1) {
            int id = readInt(sc, "Enter your farmerId: ");
            farmer = findFarmer(id);
            if (farmer == null) {
                System.out.println("No farmer found with id " + id + ".");
                return;
            }
        } else if (userType == 2) {
            String name = readLine(sc, "Enter your name: ");
            String address = readLine(sc, "Enter your address: ");
            farmer = new Farmer(farmerCount++, name, address);
            farmerList.add(farmer);
            System.out.println("Welcome " + name + "! Your farmerId is " + farmer.getFarmerId()
                    + " - remember it to log in later.");
        } else {
            System.out.println("Incorrect choice.");
            return;
        }
        farmerMenu(sc, farmer);
    }

    private static void farmerMenu(Scanner sc, Farmer farmer) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- Farmer menu (" + farmer.getName() + ") ---");
            System.out.println("  1. Add product");
            System.out.println("  2. Display my products");
            System.out.println("  3. Search retailers");
            System.out.println("  4. Place bid");
            System.out.println("  5. View my bids and offers");
            System.out.println("  6. Accept best offer for a bid");
            System.out.println("  7. View my transactions");
            System.out.println("  0. Logout");
            int action = readInt(sc, "Choice: ");
            switch (action) {
                case 1:
                    addProduct(sc, farmer);
                    break;
                case 2:
                    farmer.displayProducts();
                    break;
                case 3:
                    farmer.displayRetailers(retailerList);
                    break;
                case 4:
                    placeBid(sc, farmer);
                    break;
                case 5:
                    viewFarmerBids(farmer);
                    break;
                case 6:
                    acceptBestOffer(sc, farmer);
                    break;
                case 7:
                    viewTransactions(farmer.getTransactionHistory());
                    break;
                case 0:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Incorrect choice.");
            }
        }
    }

    private static void addProduct(Scanner sc, Farmer farmer) {
        String name = readLine(sc, "Enter the product name: ");
        int kg = readInt(sc, "Enter the quantity in kg: ");
        if (kg <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        Product p = new Product(productCount++, name, kg);
        farmer.addProduct(p);
        System.out.println("Added " + p);
    }

    private static void placeBid(Scanner sc, Farmer farmer) {
        if (farmer.getProductList().isEmpty()) {
            System.out.println("Add a product first.");
            return;
        }
        farmer.displayProducts();
        int productId = readInt(sc, "Enter the product id to bid: ");
        Product product = null;
        for (Product p : farmer.getProductList()) {
            if (p.getProductId() == productId) {
                product = p;
            }
        }
        if (product == null) {
            System.out.println("Product not found.");
            return;
        }
        int basePrice = readInt(sc, "Enter the base price: ");
        if (basePrice <= 0) {
            System.out.println("Base price must be greater than zero.");
            return;
        }
        String timeFrame = readLine(sc, "Enter the time frame (e.g. 3 days): ");
        Bid bid = new Bid(bidCount++, farmer.getFarmerId(), product, timeFrame, basePrice);
        farmer.getCurrentBids().add(bid);
        allBids.add(bid);
        System.out.println("Bid placed: " + bid);
    }

    private static void viewFarmerBids(Farmer farmer) {
        if (farmer.getCurrentBids().isEmpty()) {
            System.out.println("You have no bids.");
            return;
        }
        for (Bid bid : farmer.getCurrentBids()) {
            System.out.println(bid);
            if (bid.getRetailerPriceMap().isEmpty()) {
                System.out.println("    (no offers yet)");
            }
            for (Map.Entry<Retailer, Integer> e : bid.getRetailerPriceMap().entrySet()) {
                System.out.println("    Retailer #" + e.getKey().getRetailerId() + " "
                        + e.getKey().getName() + " offered " + e.getValue());
            }
        }
    }

    private static void acceptBestOffer(Scanner sc, Farmer farmer) {
        viewFarmerBids(farmer);
        int bidId = readInt(sc, "Enter the bid id to close: ");
        Bid bid = null;
        for (Bid b : farmer.getCurrentBids()) {
            if (b.getBidId() == bidId) {
                bid = b;
            }
        }
        if (bid == null) {
            System.out.println("Bid not found.");
            return;
        }
        if (!bid.isOpen()) {
            System.out.println("This bid is already closed.");
            return;
        }
        Retailer best = bid.getBestRetailer();
        if (best == null) {
            System.out.println("No offers to accept yet.");
            return;
        }
        int amount = bid.getRetailerPriceMap().get(best);
        bid.setCurrentStatus(Bid.Status.CLOSED);
        Transactions t = new Transactions(farmer.getFarmerId(), best.getRetailerId(), bid.getBidId(), amount);
        farmer.getTransactionHistory().add(t);
        best.getTransactionHistory().add(t);
        System.out.println("Deal done with " + best.getName() + " for " + amount + ".");
    }

    // -------------------------------------------------------------- Retailer

    private static void retailerUtil(Scanner sc) {
        System.out.println("\nPlease choose your type: 1. Existing user  2. New user");
        int userType = readInt(sc, "Choice: ");
        Retailer retailer;
        if (userType == 1) {
            int id = readInt(sc, "Enter your retailerId: ");
            retailer = findRetailer(id);
            if (retailer == null) {
                System.out.println("No retailer found with id " + id + ".");
                return;
            }
        } else if (userType == 2) {
            String name = readLine(sc, "Enter your name: ");
            String location = readLine(sc, "Enter your location: ");
            retailer = new Retailer(retailerCount++, name, location);
            retailerList.add(retailer);
            System.out.println("Welcome " + name + "! Your retailerId is " + retailer.getRetailerId()
                    + " - remember it to log in later.");
        } else {
            System.out.println("Incorrect choice.");
            return;
        }
        retailerMenu(sc, retailer);
    }

    private static void retailerMenu(Scanner sc, Retailer retailer) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- Retailer menu (" + retailer.getName() + ") ---");
            System.out.println("  1. View open bids");
            System.out.println("  2. Make an offer on a bid");
            System.out.println("  3. View my offers");
            System.out.println("  4. View my transactions");
            System.out.println("  0. Logout");
            int action = readInt(sc, "Choice: ");
            switch (action) {
                case 1:
                    viewOpenBids();
                    break;
                case 2:
                    makeOffer(sc, retailer);
                    break;
                case 3:
                    viewRetailerOffers(retailer);
                    break;
                case 4:
                    viewTransactions(retailer.getTransactionHistory());
                    break;
                case 0:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Incorrect choice.");
            }
        }
    }

    private static boolean viewOpenBids() {
        boolean any = false;
        for (Bid bid : allBids) {
            if (bid.isOpen()) {
                Farmer f = findFarmer(bid.getFarmerId());
                System.out.println(bid + " | farmer: " + (f == null ? "?" : f.getName()));
                any = true;
            }
        }
        if (!any) {
            System.out.println("There are no open bids right now.");
        }
        return any;
    }

    private static void makeOffer(Scanner sc, Retailer retailer) {
        if (!viewOpenBids()) {
            return;
        }
        int bidId = readInt(sc, "Enter the bid id: ");
        Bid bid = null;
        for (Bid b : allBids) {
            if (b.getBidId() == bidId) {
                bid = b;
            }
        }
        if (bid == null || !bid.isOpen()) {
            System.out.println("That bid is not available.");
            return;
        }
        int price = readInt(sc, "Enter your offer (base price is " + bid.getBasePrice() + "): ");
        if (bid.placeOffer(retailer, price)) {
            if (!retailer.getPlacedBids().contains(bid)) {
                retailer.getPlacedBids().add(bid);
            }
            System.out.println("Offer recorded.");
        } else {
            System.out.println("Offer rejected: it must be at least the base price.");
        }
    }

    private static void viewRetailerOffers(Retailer retailer) {
        if (retailer.getPlacedBids().isEmpty()) {
            System.out.println("You have not made any offers.");
            return;
        }
        for (Bid bid : retailer.getPlacedBids()) {
            System.out.println(bid + " | my offer: " + bid.getRetailerPriceMap().get(retailer));
        }
    }

    // --------------------------------------------------------------- Helpers

    private static void viewTransactions(List<Transactions> list) {
        if (list.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transactions t : list) {
            System.out.println(t);
        }
    }

    private static Farmer findFarmer(int id) {
        for (Farmer f : farmerList) {
            if (f.getFarmerId() == id) {
                return f;
            }
        }
        return null;
    }

    private static Retailer findRetailer(int id) {
        for (Retailer r : retailerList) {
            if (r.getRetailerId() == id) {
                return r;
            }
        }
        return null;
    }

    private static String readLine(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.hasNextLine() ? sc.nextLine().trim() : "";
    }

    /** Reads an int safely; re-prompts on bad input and returns 0 (exit/back) when input ends. */
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextLine()) {
                return 0;
            }
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
