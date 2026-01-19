package com.fintech.port.outbound;

import com.fintech.domain.model.Wallet;
import java.util.Optional;
import java.util.UUID;

/**
 * Outbound port for wallet persistence.
 * Interface defining the contract for wallet data access.
 */
public interface WalletRepository {
    Optional<Wallet> findById(UUID id);
    Wallet save(Wallet wallet);
}

