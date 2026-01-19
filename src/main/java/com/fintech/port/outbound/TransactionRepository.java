package com.fintech.port.outbound;

import com.fintech.domain.model.Transaction;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Outbound port for transaction persistence.
 * Interface defining the contract for transaction data access.
 */
public interface TransactionRepository {
    /**
     * Finds a transaction by its ID.
     */
    Optional<Transaction> findById(UUID id);
    
    /**
     * Saves a transaction.
     */
    Transaction save(Transaction transaction);
    
    /**
     * Finds all transactions for a specific wallet (both incoming and outgoing).
     */
    List<Transaction> findByWalletId(UUID walletId);
    
    /**
     * Finds all transactions from a specific wallet.
     */
    List<Transaction> findByFromWalletId(UUID fromWalletId);
    
    /**
     * Finds all transactions to a specific wallet.
     */
    List<Transaction> findByToWalletId(UUID toWalletId);
}

