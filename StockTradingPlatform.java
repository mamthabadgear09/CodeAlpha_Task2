import java.util.*;

public class StockTradingPlatform {

    static class Stock {
        String name;
        double price;

        Stock(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Stock> market = new HashMap<>();
        market.put("TCS", new Stock("TCS", 3500));
        market.put("INFY", new Stock("INFY", 1600));
        market.put("RELIANCE", new Stock("RELIANCE", 2800));

        HashMap<String, Integer> portfolio = new HashMap<>();

        double balance = 50000;

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (String s : market.keySet())
                        System.out.println(s + " - ₹" + market.get(s).price);
                    break;

                case 2:
                    System.out.print("Enter Stock Name: ");
                    String buy = sc.next().toUpperCase();

                    if (!market.containsKey(buy)) {
                        System.out.println("Stock Not Found!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int bqty = sc.nextInt();

                    double cost = bqty * market.get(buy).price;

                    if (cost > balance) {
                        System.out.println("Insufficient Balance!");
                    } else {
                        balance -= cost;
                        portfolio.put(buy, portfolio.getOrDefault(buy, 0) + bqty);
                        System.out.println("Stock Purchased Successfully!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Name: ");
                    String sell = sc.next().toUpperCase();

                    if (!portfolio.containsKey(sell)) {
                        System.out.println("You don't own this stock!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sqty = sc.nextInt();

                    int owned = portfolio.get(sell);

                    if (sqty > owned) {
                        System.out.println("Not Enough Shares!");
                    } else {
                        balance += sqty * market.get(sell).price;

                        if (sqty == owned)
                            portfolio.remove(sell);
                        else
                            portfolio.put(sell, owned - sqty);

                        System.out.println("Stock Sold Successfully!");
                    }
                    break;

                case 4:
                    System.out.println("\nPortfolio:");
                    if (portfolio.isEmpty())
                        System.out.println("No Stocks Purchased");
                    else
                        for (String s : portfolio.keySet())
                            System.out.println(s + " : " + portfolio.get(s) + " Shares");

                    System.out.println("Balance : ₹" + balance);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}