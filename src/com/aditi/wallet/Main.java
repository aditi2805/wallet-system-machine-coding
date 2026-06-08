package com.aditi.wallet;

import com.aditi.wallet.repository.IdempotencyRepository;
import com.aditi.wallet.repository.TransactionRepository;
import com.aditi.wallet.repository.UserRepository;
import com.aditi.wallet.repository.WalletRepository;
import com.aditi.wallet.service.TransactionService;
import com.aditi.wallet.service.UserService;
import com.aditi.wallet.service.WalletService;

public class Main {

    public static void main(String[] args) {

        UserRepository userRepository =
                new UserRepository();

        WalletRepository walletRepository =
                new WalletRepository();

        TransactionRepository transactionRepository =
                new TransactionRepository();

        IdempotencyRepository idempotencyRepository =
                new IdempotencyRepository();

        UserService userService =
                new UserService(
                        userRepository,
                        walletRepository
                );

        WalletService walletService =
                new WalletService(
                        walletRepository
                );

        TransactionService transactionService =
                new TransactionService(
                        walletRepository,
                        transactionRepository,
                        idempotencyRepository,
                        userRepository
                );

        userService.createUser(
                1L,
                "Aditi"
        );

        userService.createUser(
                2L,
                "Rahul"
        );

        walletService.addMoney(
                1L,
                1000
        );

        walletService.addMoney(
                2L,
                500
        );

        System.out.println(
                "Aditi Balance: "
                        + walletService.getBalance(1L)
        );

        System.out.println(
                "Rahul Balance: "
                        + walletService.getBalance(2L)
        );

        transactionService.transferMoney(
                1L,
                2L,
                200,
                "ABC123"
        );

        transactionService.transferMoney(
                1L,
                2L,
                200,
                "ABC123"
        );

        System.out.println(
                "Aditi Balance After Transfer: "
                        + walletService.getBalance(1L)
        );

        System.out.println(
                "Rahul Balance After Transfer: "
                        + walletService.getBalance(2L)
        );

        transactionService.printTransactionHistory();
    }
}