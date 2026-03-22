package org.example.walletapp.service;

import org.example.walletapp.entity.Wallet;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class WalletOpImpl implements WalletOp {

    public void deposit(Wallet wallet, BigDecimal amount) {
        BigDecimal balance = wallet.getBalance();
        wallet.setBalance(balance.add(amount));
    }

    public void withdraw(Wallet wallet, BigDecimal amount) {
        BigDecimal balance = wallet.getBalance();
        if(balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException(
                    String.format("Недостаточно средств на счёте. Текущий баланс: %s.", balance)
            );
        }
        wallet.setBalance(balance.subtract(amount));
    }

}
