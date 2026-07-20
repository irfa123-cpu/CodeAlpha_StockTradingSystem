/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingsystem;

/**
 *
 * @author PMYLS
 */
import java.io.*;
import java.util.HashMap;
public class portfolio {


    private HashMap<String, Integer> holdings = new HashMap<>();

    public void buyStock(String symbol, int quantity) {

        holdings.put(symbol,
                holdings.getOrDefault(symbol, 0) + quantity);
    }

    public void sellStock(String symbol, int quantity) {

        if (holdings.containsKey(symbol)) {

            int current = holdings.get(symbol);

            if (current >= quantity) {

                holdings.put(symbol, current - quantity);

                if (holdings.get(symbol) == 0) {
                    holdings.remove(symbol);
                }
            }
        }
    }

    public int getQuantity(String symbol) {

        return holdings.getOrDefault(symbol, 0);
    }

    public void displayPortfolio() {

        System.out.println("\n===== PORTFOLIO =====");

        if (holdings.isEmpty()) {
            System.out.println("No Stocks Purchased Yet.");
            return;
        }

        for (String stock : holdings.keySet()) {

            System.out.println(
                    stock + " : "
                            + holdings.get(stock)
                            + " Shares");
        }
    }

    public void savePortfolio() {

        try {

            FileWriter writer =
                    new FileWriter("portfolio.txt");

            for (String stock : holdings.keySet()) {

                writer.write(
                        stock + ","
                                + holdings.get(stock)
                                + "\n");
            }

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error Saving Portfolio");
        }
    }

    public void loadPortfolio() {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("portfolio.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                holdings.put(
                        data[0],
                        Integer.parseInt(data[1]));
            }

            reader.close();

        } catch (IOException e) {

            System.out.println(
                    "No Previous Portfolio Found.");
        }
    }
}
