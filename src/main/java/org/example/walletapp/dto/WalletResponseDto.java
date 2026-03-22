package org.example.walletapp.dto;


import java.math.BigDecimal;
public class WalletResponseDto{

    String walletId;
    BigDecimal balance;
    public WalletResponseDto(String walletId, BigDecimal balance) {
        this.walletId = walletId;
        this.balance = balance;
    }

    public String getWalletId() {
        return walletId;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
