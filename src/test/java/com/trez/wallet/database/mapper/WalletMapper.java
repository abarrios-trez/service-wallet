package com.trez.wallet.database.mapper;

import com.trez.wallet.database.entity.WalletEntity;
import com.trez.wallet.modules.wallet.domain.model.Wallet;
import org.springframework.stereotype.Component;

@Component
public class WalletMapper {

    public Wallet toDomain(WalletEntity entity) {
        return Wallet.builder()
                .id(entity.getId())
                .customerId(entity.getCustomerId())
                .companyId(entity.getCompanyId())
                .balance(entity.getBalance())
                .availableBalance(entity.getAvailableBalance())
                .totalGameBalance(entity.getTotalGameBalance())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public WalletEntity toEntity(Wallet wallet) {
        return WalletEntity.builder()
                .customerId(wallet.getCustomerId())
                .companyId(wallet.getCompanyId())
                .balance(wallet.getBalance())
                .availableBalance(wallet.getAvailableBalance())
                .totalGameBalance(wallet.getTotalGameBalance())
                .build();
    }
}