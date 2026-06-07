import java.util.*;
import java.io.*;

// Stock Class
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
        System.out.println(symbol + " - " + name + " : ₹" + price);
    }
}

// Portfolio Class
class Portfolio {
    private HashMap<String, Integer> holdings = new HashMap<>();

    public void buyStock(String symbol, int quantity) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
    }

    public void sellStock(String symbol, int quantity) {
        if (holdings.containsKey(symbol)) {
            int current = holdings.get(symbol);

            if (current >= quantity) {
                holdings.put(symbol, current - quantity);

                if (holdings.get(symbol) == 0) {
                    holdings.remove(symbol);
                }

                System.out.println("Stock sold successfully.");
            } else {
                System.out.println("Not enough shares.");
            }
        } else {
            System.out.println("Stock not found in portfolio.");
        }
    }

    public HashMap<String, Integer> getHoldings() {
        return holdings;
    }

    public void displayPortfolio(List<Stock> marketStocks) {
        double totalValue = 0;

        System.out.println("\n===== Portfolio =====");

        if (holdings.isEmpty()) {
            System.out.println("No stocks owned.");
            return;
        }

        for (String symbol : holdings.keySet()) {
            int quantity = holdings.get(symbol);

            for (Stock stock : marketStocks) {
                if (stock.getSymbol().equals(symbol)) {
                    double value = quantity * stock.getPrice();
                    totalValue += value;

                    System.out.println(symbol +
                            " | Shares: " + quantity +
                            " | Value: ₹" + value);
                }
            }
        }

        System.out.println("Total Portfolio Value: ₹" + totalValue);
    }

    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("portfolio.txt");

            for (String symbol : holdings.keySet()) {
                writer.write(symbol + "," + holdings.get(symbol) + "\n");
            }

            writer.close();
            System.out.println("Portfolio saved to portfolio.txt");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}

// Main Class
public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Stock> marketStocks = new ArrayList<>();

        marketStocks.add(new Stock("TCS", "Tata Consultancy Services", 3800));
        marketStocks.add(new Stock("INFY", "Infosys", 1600));
        marketStocks.add(new Stock("RELI", "Reliance Industries", 2900));
        marketStocks.add(new Stock("HDFC", "HDFC Bank", 1700));

        Portfolio portfolio = new Portfolio();

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Save Portfolio");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (Stock stock : marketStocks) {
                        stock.displayStock();
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    boolean found = false;

                    for (Stock stock : marketStocks) {
                        if (stock.getSymbol().equalsIgnoreCase(buySymbol)) {
                            portfolio.buyStock(stock.getSymbol(), buyQty);
                            System.out.println("Stock purchased.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Invalid stock symbol.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    portfolio.sellStock(sellSymbol.toUpperCase(), sellQty);
                    break;

                case 4:
                    portfolio.displayPortfolio(marketStocks);
                    break;

                case 5:
                    portfolio.saveToFile();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}