package com.fintech.application.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fintech.domain.exception.InvalidTransactionException;
import com.fintech.domain.exception.WalletNotFoundException;
import com.fintech.domain.model.Transaction;
import com.fintech.domain.model.Wallet;
import com.fintech.port.outbound.TransactionRepository;
import com.fintech.port.outbound.WalletRepository;

/**
 * Application service for transfer use case.
 * Orchestrates domain logic through ports.
 */
@Service
public class TransferService {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public TransferService(
        WalletRepository walletRepository,
        TransactionRepository transactionRepository
    ) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public UUID transfer(UUID fromId, UUID toId, BigDecimal amount) {
        // Create transaction record (audit trail)
        Transaction transaction = Transaction.createTransfer(
            fromId,
            toId,
            amount,
            "Transfer from wallet " + fromId + " to wallet " + toId
        );

        try {
            // Retrieve wallets
            Wallet fromWallet = walletRepository.findById(fromId)
                .orElseThrow(() -> new WalletNotFoundException(fromId));

            Wallet toWallet = walletRepository.findById(toId)
                .orElseThrow(() -> new WalletNotFoundException(toId));

            // Execute domain logic (business rules enforced)
            Wallet updatedFromWallet = fromWallet.withdraw(amount);
            Wallet updatedToWallet = toWallet.deposit(amount);

            // Persist wallet changes
            walletRepository.save(updatedFromWallet);
            walletRepository.save(updatedToWallet);

            // Mark transaction as completed
            Transaction completedTransaction = transaction.markCompleted();
            transactionRepository.save(completedTransaction);

            return completedTransaction.id();

        } catch (Exception e) {
            // Mark transaction as failed and rethrow
            Transaction failedTransaction = transaction.markFailed();
            transactionRepository.save(failedTransaction);

            throw new InvalidTransactionException(
                "Transfer failed: " + e.getMessage(),
                e
            );
        }
    }
}

