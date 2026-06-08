package com.aditi.wallet.model;
import java.time.LocalDateTime;

public class Transaction {

    private String transactionId;
    private Long senderId;
    private Long receiverId;
    private double amount;
    private LocalDateTime createdAt;

    public Transaction(String transactionId,
                       Long senderId,
                       Long receiverId,
                       double amount,
                       LocalDateTime createdAt) {

        this.transactionId = transactionId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}