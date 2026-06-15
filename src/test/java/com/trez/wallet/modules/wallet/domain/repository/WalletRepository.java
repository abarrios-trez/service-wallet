package com.trez.wallet.modules.wallet.domain.repository;

import com.trez.wallet.modules.wallet.domain.model.Wallet;

import java.math.BigDecimal;

public interface WalletRepository {
    Wallet findByCustomer();

    Wallet findById();

    Wallet add(String walletId, BigDecimal amount);

    Wallet sub(String walletId, BigDecimal amount);

    Wallet save(Wallet wallet);
}
