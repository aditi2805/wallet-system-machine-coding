package com.aditi.wallet.service;

import com.aditi.wallet.model.Wallet;
import com.aditi.wallet.repository.WalletRepository;

public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public void addMoney(Long userId, double amount) {

        Wallet wallet = walletRepository.findByUserId(userId);

        if (wallet == null) {
            System.out.println("Wallet not found.");
            return;
        }

        wallet.setBalance(wallet.getBalance() + amount);

        walletRepository.save(wallet);

        System.out.println("Money added successfully.");
    }

    public double getBalance(Long userId) {

        Wallet wallet = walletRepository.findByUserId(userId);

        if (wallet == null) {
            return 0.0;
        }

        return wallet.getBalance();
    }
}