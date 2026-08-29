import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Stock {
    private String symbol;
    private String name;
    private double price;

    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void displayStock() {
        System.out.println(symbol + " - " + name +
                " | Price: ₹" + price);
    }
}

class User {
    private String name;
    private double balance;
    private HashMap<String, Integer> portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    public void buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if (totalCost <= balance) {

            balance = balance - totalCost;

            portfolio.put(
                    stock.getSymbol(),
                    portfolio.getOrDefault(stock.getSymbol(), 0)
                            + quantity
            );

            System.out.println("Stock purchased successfully!");
            System.out.println("Total Cost: ₹" + totalCost);

        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {

        int ownedQuantity =
                portfolio.getOrDefault(stock.getSymbol(), 0);

        if (ownedQuantity >= quantity) {

            double totalAmount =
                    stock.getPrice() * quantity;

            balance = balance + totalAmount;

            portfolio.put(
                    stock.getSymbol(),
                    ownedQuantity - quantity
            );

            System.out.println("Stock sold successfully!");
            System.out.println("Amount Received: ₹" + totalAmount);

        } else {
            System.out.println("You do not have enough stocks!");
        }
    }

    public void displayPortfolio() {

        System.out.println("\n===== YOUR PORTFOLIO =====");

        System.out.println("User Name: " + name);
        System.out.println("Available Balance: ₹" + balance);

        System.out.println("\nStocks Owned:");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased yet.");
        } else {

            for (Map.Entry<String, Integer> entry :
                    portfolio.entrySet()) {

                if (entry.getValue() > 0) {
                    System.out.println(
                            entry.getKey() +
                                    " : " +
                                    entry.getValue() +
                                    " shares"
                    );
                }
            }
        }

        System.out.println("==========================");
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Available Stocks
        HashMap<String, Stock> market = new HashMap<>();

        market.put(
                "TCS",
                new Stock("TCS", "Tata Consultancy Services", 3500)
        );

        market.put(
                "INFY",
                new Stock("INFY", "Infosys", 1500)
        );

        market.put(
                "RELIANCE",
                new Stock("RELIANCE", "Reliance Industries", 2800)
        );

        System.out.println("===== STOCK TRADING PLATFORM =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new User(name, 100000);

        int choice;

        do {

            System.out.println("\n1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n===== MARKET DATA =====");

                    for (Stock stock : market.values()) {
                        stock.displayStock();
                    }

                    break;

                case 2:

                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    System.out.print("Enter Quantity: ");
                    int buyQuantity = sc.nextInt();

                    if (market.containsKey(buySymbol)) {

                        user.buyStock(
                                market.get(buySymbol),
                                buyQuantity
                        );

                    } else {
                        System.out.println("Stock not found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    System.out.print("Enter Quantity: ");
                    int sellQuantity = sc.nextInt();

                    if (market.containsKey(sellSymbol)) {

                        user.sellStock(
                                market.get(sellSymbol),
                                sellQuantity
                        );

                    } else {
                        System.out.println("Stock not found!");
                    }

                    break;

                case 4:

                    user.displayPortfolio();

                    break;

                case 5:

                    System.out.println(
                            "Thank you for using Stock Trading Platform!"
                    );

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}