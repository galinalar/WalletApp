package org.example.walletapp.service;

import org.example.walletapp.entity.Wallet;

import java.math.BigDecimal;

public interface WalletOp {
    void deposit(Wallet wallet, BigDecimal amount);
    void withdraw(Wallet wallet, BigDecimal amount);
}
