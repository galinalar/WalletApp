package org.example.walletapp.service;


import org.example.walletapp.dto.WalletRequestDto;
import org.example.walletapp.dto.WalletResponseDto;

public interface WalletService {
    WalletResponseDto getWallet(String walletId);
    WalletResponseDto processTransaction(WalletRequestDto walletRequestDto);
}
