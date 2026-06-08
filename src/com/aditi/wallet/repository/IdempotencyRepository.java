package com.aditi.wallet.repository;

import java.util.HashMap;
import java.util.Map;

public class IdempotencyRepository {

    private final Map<String, String> idempotencyRecords = new HashMap<>();

    public void save(String key, String transactionId) {
        idempotencyRecords.put(key, transactionId);
    }

    public boolean exists(String key) {
        return idempotencyRecords.containsKey(key);
    }

    public String getTransactionId(String key) {
        return idempotencyRecords.get(key);
    }
}