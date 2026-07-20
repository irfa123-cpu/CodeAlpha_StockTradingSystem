/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingsystem;

/**
 *
 * @author PMYLS
 */
public class StockTrading {

    static Iterable<StockTrading> getPrice;
    private String symbol;
    private String companyName;
    private double price;
    StockTrading (String symbol, String companyName,double price){
        this.symbol=symbol;
        this.companyName=companyName;
        this.price=price;
    }
    public String getSymbol(){
        return symbol;
    }
    public String getcompanyName(){
        return companyName;
                }
    public double getPrice(){
        return price;
    }
    
        
    }

