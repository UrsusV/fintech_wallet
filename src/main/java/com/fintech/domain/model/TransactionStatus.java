package com.fintech.domain.model;

/**
 * Enum representing the status of a transaction.
 */
public enum TransactionStatus {
    PENDING,    // Transaction initiated but not yet completed
    COMPLETED,  // Transaction successfully completed
    FAILED,     // Transaction failed
    REVERSED    // Transaction was reversed/rolled back
}

