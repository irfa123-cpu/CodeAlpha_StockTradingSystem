/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingsystem;

/**
 *
 * @author PMYLS
 */
public class user {
    private String userName;
    private double balance;
    user(String userName, double balance){
        this.userName=userName;
        this.balance=balance;
    }
     public String getName() {
        return userName;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        balance -= amount;
    }
}

