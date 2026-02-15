package com.example.tigrbank;

import java.time.LocalDate;

public class Operation {
    private static int counter = 0;
    private int id;
    private Type type;
    private int bank_account_id;
    private double amount;
    private LocalDate date;
    private String description;
    private int category_id;

    public Operation(Type type, int bank_account_id, double amount, LocalDate date, String description, int category_id) {
        id = counter++;
        this.type = type;
        this.bank_account_id = bank_account_id;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.category_id = category_id;
    }
    public Operation(Type type, int bank_account_id, double amount, LocalDate date, int category_id) {
        id = counter++;
        this.type = type;
        this.bank_account_id = bank_account_id;
        this.amount = amount;
        this.date = date;
        this.description = null;
        this.category_id = category_id;
    }
    
    int getId() {
        return id;
    }
    Type getType() {
        return type;
    }
    int getBankAccountId() {
        return bank_account_id;
    }
    double getAmount() {
        return amount;
    }
    LocalDate getDate() {
        return date;
    }
    String getDescription() {
        return description;
    }
    int getCategoryId() {
        return category_id;
    }
    void setType(Type type) {
        this.type = type;
    }
    void setBankAccountId(int bank_account_id) {
        this.bank_account_id = bank_account_id;
    }
    void setAmount(double amount) {
        this.amount = amount;
    }
    void setDate(LocalDate date) {
        this.date = date;
    }
    void setDescription(String description) {
        this.description = description;
    }
    void setCategoryId(int category_id) {
        this.category_id = category_id;
    }
}
