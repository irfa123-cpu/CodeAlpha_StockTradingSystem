/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.stocktradingsystem;

/**
 *
 * @author PMYLS
 */

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class StocktradingSystem {
 static ArrayList<StockTrading> market =
            new ArrayList<>();

   static ArrayList<transaction> transactions =
        new ArrayList<>();

    static user user =
            new user("IRFA", 10000);

    static portfolio portfolio =
            new portfolio();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        portfolio.loadPortfolio();

        market.add(
                new StockTrading(
                        "AAPL",
                        "Apple",
                        200));

        market.add(
                new StockTrading(
                        "TSLA",
                        "Tesla",
                        300));

        market.add(
                new StockTrading(
                        "GOOG",
                        "Google",
                        250));

        int choice;

        do {

            System.out.println("\n=======================");
            System.out.println(" STOCK TRADING SYSTEM ");
            System.out.println("=======================");

            System.out.println(
                    "\nBalance: $"
                            + user.getBalance());

            System.out.println("\n1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Exit");

            System.out.print(
                    "\nEnter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayMarketData();
                    break;

                case 2:
                    buyStock(sc);
                    break;

                case 3:
                    sellStock(sc);
                    break;

                case 4:
                    portfolio.displayPortfolio();
                    break;

                case 5:
                    showTransactions();
                    break;

                case 6:
                    System.out.println(
                            "\nThank You!");
                    break;

                default:
                    System.out.println(
                            "\nInvalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    public static void displayMarketData() {

        System.out.println(
                "\n===== MARKET DATA =====");

        for (StockTrading stock : market) {

            System.out.println(
                    stock.getSymbol()
                            + " | "
                            + stock.getcompanyName()
                            + " | $"
                            + stock.getPrice());
        }
    }

    public static void buyStock(Scanner sc) {

        System.out.print(
                "\nEnter Stock Symbol: ");

        String symbol =
                sc.next().toUpperCase();

        StockTrading stock =
                findStock(symbol);

        if (stock == null) {

            System.out.println(
                    "Stock Not Found!");

            return;
        }

        System.out.print(
                "Enter Quantity: ");

        int qty =
                sc.nextInt();

        double totalCost =
                stock.getPrice() * qty;

        if (user.getBalance() >= totalCost) {

            user.withdraw(totalCost);

            portfolio.buyStock(
                    symbol,
                    qty);

            portfolio.savePortfolio();

            transaction t =
                    new transaction(
                            "BUY",
                            symbol,
                            qty);

            transactions.add(t);

            saveTransaction(t.toString());

            System.out.println(
                    "Stock Purchased Successfully.");
        }

        else {

            System.out.println(
                    "Insufficient Balance.");
        }
    }

    public static void sellStock(Scanner sc) {

        System.out.print(
                "\nEnter Stock Symbol: ");

        String symbol =
                sc.next().toUpperCase();

        StockTrading stock =
                findStock(symbol);

        if (stock == null) {

            System.out.println(
                    "Stock Not Found!");

            return;
        }

        System.out.print(
                "Enter Quantity: ");

        int qty =
                sc.nextInt();

        if (portfolio.getQuantity(symbol)
                >= qty) {

            portfolio.sellStock(
                    symbol,
                    qty);

            portfolio.savePortfolio();

            double amount =
                    stock.getPrice() * qty;

            user.deposit(amount);

            transaction t =
                    new transaction(
                            "SELL",
                            symbol,
                            qty);

            transactions.add(t);

            saveTransaction(t.toString());

            System.out.println(
                    "Stock Sold Successfully.");
        }

        else {

            System.out.println(
                    "Not Enough Shares.");
        }
    }

    public static void showTransactions() {

        System.out.println(
                "\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {

            System.out.println(
                    "No Transactions Yet.");

            return;
        }

        for (transaction t : transactions) {

            System.out.println(t);
        }
    }

    public static StockTrading findStock(
            String symbol) {

        for (StockTrading stock : market) {

            if (stock.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                return stock;
            }
        }

        return null;
    }

    public static void saveTransaction(
            String data) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "transactions.txt",
                            true);

            writer.write(data + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error Saving Transaction.");
        }
    }
}
    
