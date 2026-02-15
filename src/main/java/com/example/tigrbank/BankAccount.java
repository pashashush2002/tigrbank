package com.example.tigrbank;

public class BankAccount {
    private static int counter = 0;
    private int id;
    private String name;
    private double balance;

    public BankAccount(String name){
        id = counter++;
        this.name = name;
        balance = 0;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    void setName(String name) {
        this.name = name;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
}
