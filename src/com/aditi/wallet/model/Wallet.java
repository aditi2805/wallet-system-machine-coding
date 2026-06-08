package com.aditi.wallet.model;

public class Wallet {

    private Long userId;
    private double balance;

    public Wallet(Long userId, double balance) {
        this.userId = userId;
        this.balance = balance;
    }

    public Long getUserId() {
        return userId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}