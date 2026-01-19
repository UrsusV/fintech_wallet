package com.fintech.application.service;

import com.fintech.domain.exception.WalletNotFoundException;
import com.fintech.domain.model.Wallet;
import com.fintech.port.outbound.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Application service for transfer use case.
 * Orchestrates domain logic through ports.
 */
@Service
public class TransferService {
    private final WalletRepository walletRepository;

    public TransferService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public void transfer(UUID fromId, UUID toId, BigDecimal amount) {
        Wallet fromWallet = walletRepository.findById(fromId)
            .orElseThrow(() -> new WalletNotFoundException(fromId));

        Wallet toWallet = walletRepository.findById(toId)
            .orElseThrow(() -> new WalletNotFoundException(toId));

        Wallet updatedFromWallet = fromWallet.withdraw(amount);
        Wallet updatedToWallet = toWallet.deposit(amount);

        walletRepository.save(updatedFromWallet);
        walletRepository.save(updatedToWallet);
    }
}

