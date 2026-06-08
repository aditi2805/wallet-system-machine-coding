package com.aditi.wallet.service;

import com.aditi.wallet.model.User;
import com.aditi.wallet.model.Wallet;
import com.aditi.wallet.repository.UserRepository;
import com.aditi.wallet.repository.WalletRepository;

public class UserService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public UserService(UserRepository userRepository,
                       WalletRepository walletRepository) {

        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
    }

    public void createUser(Long userId, String name) {

        User user = new User(userId, name);

        userRepository.save(user);

        Wallet wallet = new Wallet(userId, 0.0);

        walletRepository.save(wallet);

        System.out.println("User created successfully.");
    }

    public User getUser(Long userId) {
        return userRepository.findById(userId);
    }
}