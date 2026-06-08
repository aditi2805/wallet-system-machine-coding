package com.aditi.wallet.model;

public class IdempotencyRecord {

    private String key;
    private String transactionId;

    public IdempotencyRecord(String key, String transactionId) {
        this.key = key;
        this.transactionId = transactionId;
    }

    public String getKey() {
        return key;
    }

    public String getTransactionId() {
        return transactionId;
    }
}