# Farmer And Retailer Application

A basic console application using Object Oriented principles.
Farmers deal directly with retailers without a middleman: a farmer puts a product up for bid
with a base price, retailers make offers (at or above the base price), and the farmer accepts
the best offer.

![Use case diagram](docs/use-case-diagram.png)

## Requirements
- JDK 17 or newer
- Maven 3.6+ (optional - you can also compile with plain `javac`)

## Build and run

**With Maven**
```bash
mvn package
java -jar target/farmer-and-retailer-application-1.0.0.jar
```

**With plain javac**
```bash
mkdir out
javac -d out src/main/java/farmer_and_retailer/*.java
java -cp out farmer_and_retailer.Portal
```
**Output**
```bash
![A console window displaying the title Farmer Login, with options for an existing farmer or a new farmer.](docs/Farmer_Login.png)
![A console window displaying the title Retailer Login, with options for an existing retailer or a new retailer.](docs/Retailer_Login.png)
```
**How to use**
```bash
1. Choose **Retailer -> New user** and register (note your retailerId).
2. Choose **Farmer -> New user**, register, add a product, then **Place bid**.
3. Log in as a retailer (**Existing user**), **View open bids** and **Make an offer**.
4. Log in as the farmer again and use **Accept best offer** to close the bid.

Data is stored in memory only, so it is lost when the program exits.
