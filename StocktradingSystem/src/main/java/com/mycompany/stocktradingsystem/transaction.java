/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingsystem;

/**
 *
 * @author PMYLS
 */
public class transaction {
    private String type;
    private String stockSymbol;
    private int quantity;
    transaction(String type,String stockSymbol,int quantity){
    this.type=type;
    this.stockSymbol=stockSymbol;
    this.quantity=quantity;
}
    @Override
    public String toString(){
        return type + " | " + stockSymbol + " | " + quantity + "Shares";
        
    }
}
