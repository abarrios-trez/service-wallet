package com.trez.wallet.modules.wallet.infrastructure.controllers;

import com.trez.wallet.modules.wallet.application.WalletService;
import com.trez.wallet.modules.wallet.dto.AddDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/wallet")
public class WalletController {
    @Autowired
    private WalletService walletService;

    @PostMapping
    public ResponseEntity<Void> add(@RequestBody AddDTO addDTO) {
        this.walletService.add(addDTO.getWalletId(), addDTO.getAmount());

        return ResponseEntity.ok().build();
    }
}
