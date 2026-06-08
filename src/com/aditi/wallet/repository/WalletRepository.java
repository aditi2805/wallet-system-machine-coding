package com.aditi.wallet.repository;

import com.aditi.wallet.model.Wallet;

import java.util.HashMap;
import java.util.Map;

public class WalletRepository {

    private final Map<Long, Wallet> wallets = new HashMap<>();

    public void save(Wallet wallet) {
        wallets.put(wallet.getUserId(), wallet);
    }

    public Wallet findByUserId(Long userId) {
        return wallets.get(userId);
    }
}