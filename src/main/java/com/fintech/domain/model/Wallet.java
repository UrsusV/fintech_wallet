package com.fintech.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Domain model for Wallet.
 * Pure domain logic - no JPA dependencies.
 */
public record Wallet(UUID id, BigDecimal balance) {
    public Wallet {
        if (id == null) {
            throw new IllegalArgumentException("Wallet ID cannot be null");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance must be non-negative");
        }
    }

    public Wallet withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        return new Wallet(id, balance.subtract(amount));
    }

    public Wallet deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        return new Wallet(id, balance.add(amount));
    }

}

