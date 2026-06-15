package com.trez.wallet.modules.wallet.infrastructure.implementations;

import com.trez.wallet.modules.wallet.domain.model.Wallet;
import com.trez.wallet.modules.wallet.domain.repository.WalletRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public class WalletPostgresRepository implements WalletRepository {
    private final JpaRepository jpaRepository;

    public WalletPostgresRepository(JpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Wallet findByCustomer() {
        return null;
    }

    @Override
    public Wallet findById() {
        return null;
    }

    @Override
    public Wallet add(String walletId, BigDecimal amount) {
        return null;
    }

    @Override
    public Wallet sub(String walletId, BigDecimal amount) {
        return null;
    }

    @Override
    public Wallet save(Wallet wallet) {
        return null;
    }
}
