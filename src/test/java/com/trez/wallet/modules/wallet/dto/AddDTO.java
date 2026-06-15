package com.trez.wallet.modules.wallet.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddDTO {
    String walletId;
    BigDecimal amount;
}
