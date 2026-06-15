package com.trez.wallet.modules.wallet.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Wallet {
    private String id;
    private String customerId;
    private String companyId;
    private BigDecimal balance;
    private BigDecimal availableBalance;
    private BigDecimal totalGameBalance;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
