package com.fintech.domain.model;

/**
 * Enum representing the type of transaction.
 */
public enum TransactionType {
    DEBIT,      // Money going out
    CREDIT,     // Money coming in
    TRANSFER    // Money moving between wallets
}

