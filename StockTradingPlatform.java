import java.util.Scanner;
import java.util.ArrayList;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Stock> portfolio = new ArrayList<>();

        portfolio.add(new Stock("TCS", 3500));
        portfolio.add(new Stock("Infosys", 1500));
        portfolio.add(new Stock("Reliance", 2500));

        System.out.println("===== Stock Trading Platform =====");
        boolean running = true;

        while (running) {
            System.out.println("\n1. View Stocks\n2. Buy Stock\n3. Sell Stock\n4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Stocks:");
                    for (int i = 0; i < portfolio.size(); i++) {
                        System.out.println((i + 1) + ". " + portfolio.get(i).name + " - Rs." + portfolio.get(i).price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock number to buy: ");
                    int buyIndex = sc.nextInt() - 1;
                    if (buyIndex >= 0 && buyIndex < portfolio.size()) {
                        System.out.println("You bought " + portfolio.get(buyIndex).name);
                    } else {
                        System.out.println("Invalid stock!");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock number to sell: ");
                    int sellIndex = sc.nextInt() - 1;
                    if (sellIndex >= 0 && sellIndex < portfolio.size()) {
                        System.out.println("You sold " + portfolio.get(sellIndex).name);
                    } else {
                        System.out.println("Invalid stock!");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting platform...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
