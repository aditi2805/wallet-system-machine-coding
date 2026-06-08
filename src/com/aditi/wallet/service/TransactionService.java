package com.aditi.wallet.service;

import com.aditi.wallet.model.Transaction;
import com.aditi.wallet.model.Wallet;
import com.aditi.wallet.repository.IdempotencyRepository;
import com.aditi.wallet.repository.TransactionRepository;
import com.aditi.wallet.repository.WalletRepository;
import java.time.LocalDateTime;
import com.aditi.wallet.model.User;
import com.aditi.wallet.repository.UserRepository;

public class TransactionService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final IdempotencyRepository idempotencyRepository;
    private final UserRepository userRepository;

    private int transactionCounter = 1;

    public TransactionService(
            WalletRepository walletRepository,
            TransactionRepository transactionRepository,
            IdempotencyRepository idempotencyRepository,
            UserRepository userRepository) {

        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.idempotencyRepository = idempotencyRepository;
        this.userRepository = userRepository;
    }

    public void transferMoney(Long senderId,
                              Long receiverId,
                              double amount,
                              String idempotencyKey) {

        if (idempotencyRepository.exists(idempotencyKey)) {

            System.out.println(
                    "Transaction already processed. Transaction ID: "
                            + idempotencyRepository.getTransactionId(idempotencyKey)
            );

            return;
        }

        Wallet senderWallet = walletRepository.findByUserId(senderId);
        Wallet receiverWallet = walletRepository.findByUserId(receiverId);

        if (senderWallet == null || receiverWallet == null) {
            System.out.println("Invalid sender or receiver.");
            return;
        }

        if (senderWallet.getBalance() < amount) {
            System.out.println("Insufficient balance.");
            return;
        }

        senderWallet.setBalance(
                senderWallet.getBalance() - amount
        );

        receiverWallet.setBalance(
                receiverWallet.getBalance() + amount
        );

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        String transactionId = "TXN" + transactionCounter++;

        Transaction transaction = new Transaction(
                transactionId,
                senderId,
                receiverId,
                amount,
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        idempotencyRepository.save(
                idempotencyKey,
                transactionId
        );

        System.out.println(
                "Transfer successful. Transaction ID: "
                        + transactionId
        );
    }

    public void printTransactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction transaction : transactionRepository.findAll()) {

            User sender = userRepository.findById(
                    transaction.getSenderId()
            );

            User receiver = userRepository.findById(
                    transaction.getReceiverId()
            );

            System.out.println(
                    transaction.getTransactionId()
                            + " | "
                            + sender.getName()
                            + " -> "
                            + receiver.getName()
                            + " | Amount: "
                            + transaction.getAmount()
                            + " | Time: "
                            + transaction.getCreatedAt()
            );
        }
    }
}