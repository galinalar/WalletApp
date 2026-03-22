package org.example.walletapp.controller;

import jakarta.validation.Valid;
import org.example.walletapp.dto.WalletRequestDto;
import org.example.walletapp.dto.WalletResponseDto;
import org.example.walletapp.service.WalletService;
import org.hibernate.validator.constraints.UUID;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST-контроллер для управления счетами
 */
@RestController
@Validated
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }


    @GetMapping("/wallets/{walletId}")
    public WalletResponseDto getWalletInfo(
            @UUID
            @PathVariable
            String walletId
    ) {
        return walletService.getWallet(walletId);
    }

    @PostMapping("/wallet")
    public WalletResponseDto updateBalance(
            @Valid
            @RequestBody
            WalletRequestDto walletRequestDto
    ) {
        return walletService.processTransaction(walletRequestDto);
    }

}
