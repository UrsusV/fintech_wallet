package com.fintech.domain.exception;

import java.util.UUID;

/**
 * Domain exception for when a wallet is not found.
 */
public class WalletNotFoundException extends RuntimeException {
    public WalletNotFoundException(UUID walletId) {

        super("Wallet not found with ID: " + walletId);

    }
}

