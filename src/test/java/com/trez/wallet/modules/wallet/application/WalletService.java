package com.trez.wallet.modules.wallet.application;

import com.trez.wallet.modules.wallet.domain.repository.WalletRepository;

import java.math.BigDecimal;

public class WalletService {
    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public void add(String walletId, BigDecimal amount) {
       this.walletRepository.add(walletId, amount);
    }
}
