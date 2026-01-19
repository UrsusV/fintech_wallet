package com.fintech.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Domain model for Transaction.
 * Represents an immutable record of a financial transaction.
 * Pure domain logic - no JPA dependencies.
 */
public record Transaction(
    UUID id,
    UUID fromWalletId,
    UUID toWalletId,
    BigDecimal amount,
    TransactionType type,
    TransactionStatus status,
    LocalDateTime timestamp,
    String description
) {
    /**
     * Compact constructor with validation (business rules).
     */
    public Transaction {
        if (id == null) {
            throw new IllegalArgumentException("Transaction ID cannot be null");
        }
        
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");
        }
        
        if (type == null) {
            throw new IllegalArgumentException("Transaction type cannot be null");
        }
        
        if (status == null) {
            throw new IllegalArgumentException("Transaction status cannot be null");
        }
        
        if (timestamp == null) {
            throw new IllegalArgumentException("Transaction timestamp cannot be null");
        }
        
        // Business rule: TRANSFER type must have both fromWalletId and toWalletId
        if (type == TransactionType.TRANSFER) {
            if (fromWalletId == null || toWalletId == null) {
                throw new IllegalArgumentException("TRANSFER transactions must have both fromWalletId and toWalletId");
            }
            if (fromWalletId.equals(toWalletId)) {
                throw new IllegalArgumentException("Cannot transfer to the same wallet");
            }
        }
        
        // Business rule: DEBIT must have fromWalletId
        if (type == TransactionType.DEBIT && fromWalletId == null) {
            throw new IllegalArgumentException("DEBIT transaction must have fromWalletId");
        }
        
        // Business rule: CREDIT must have toWalletId
        if (type == TransactionType.CREDIT && toWalletId == null) {
            throw new IllegalArgumentException("CREDIT transaction must have toWalletId");
        }
    }
    
    /**
     * Creates a new Transaction for a transfer between wallets.
     */
    public static Transaction createTransfer(
        UUID fromWalletId, 
        UUID toWalletId, 
        BigDecimal amount, 
        String description
    ) {
        return new Transaction(
            UUID.randomUUID(),
            fromWalletId,
            toWalletId,
            amount,
            TransactionType.TRANSFER,
            TransactionStatus.PENDING,
            LocalDateTime.now(),
            description
        );
    }
    
    /**
     * Creates a new Transaction for a debit (withdrawal).
     */
    public static Transaction createDebit(
        UUID fromWalletId, 
        BigDecimal amount, 
        String description
    ) {
        return new Transaction(
            UUID.randomUUID(),
            fromWalletId,
            null,
            amount,
            TransactionType.DEBIT,
            TransactionStatus.PENDING,
            LocalDateTime.now(),
            description
        );
    }
    
    /**
     * Creates a new Transaction for a credit (deposit).
     */
    public static Transaction createCredit(
        UUID toWalletId, 
        BigDecimal amount, 
        String description
    ) {
        return new Transaction(
            UUID.randomUUID(),
            null,
            toWalletId,
            amount,
            TransactionType.CREDIT,
            TransactionStatus.PENDING,
            LocalDateTime.now(),
            description
        );
    }
    
    /**
     * Marks this transaction as completed.
     * Returns a new Transaction with COMPLETED status.
     */
    public Transaction markCompleted() {
        if (status == TransactionStatus.COMPLETED) {
            throw new IllegalStateException("Transaction is already completed");
        }
        return new Transaction(
            id, fromWalletId, toWalletId, amount, 
            type, TransactionStatus.COMPLETED, timestamp, description
        );
    }
    
    /**
     * Marks this transaction as failed.
     * Returns a new Transaction with FAILED status.
     */
    public Transaction markFailed() {
        if (status == TransactionStatus.COMPLETED) {
            throw new IllegalStateException("Cannot mark a completed transaction as failed");
        }
        return new Transaction(
            id, fromWalletId, toWalletId, amount, 
            type, TransactionStatus.FAILED, timestamp, description
        );
    }
    
    /**
     * Marks this transaction as reversed.
     * Returns a new Transaction with REVERSED status.
     */
    public Transaction markReversed() {
        if (status != TransactionStatus.COMPLETED) {
            throw new IllegalStateException("Only completed transactions can be reversed");
        }
        return new Transaction(
            id, fromWalletId, toWalletId, amount, 
            type, TransactionStatus.REVERSED, timestamp, description
        );
    }
}

