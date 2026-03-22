package org.example.walletapp.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.walletapp.dto.WalletRequestDto;
import org.example.walletapp.dto.WalletResponseDto;
import org.example.walletapp.entity.Wallet;
import org.example.walletapp.mapper.WalletMapper;
import org.example.walletapp.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletMapper walletMapper;
    private WalletRepository walletRepository;
    private WalletOpImpl walletOperations;

    public WalletServiceImpl(
            WalletRepository walletRepository,
            WalletMapper walletMapper, WalletOpImpl walletOperations
    ) {
        this.walletRepository = walletRepository;
        this.walletMapper = walletMapper;
        this.walletOperations = walletOperations;
    }

    public WalletResponseDto getWallet(String walletId) {
        Wallet wallet = walletRepository.findById(UUID.fromString(walletId))
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found by id: " + walletId));
        return walletMapper.toDto(wallet);
    }

    @Transactional
    public WalletResponseDto processTransaction(WalletRequestDto walletRequestDto) {
        Wallet wallet = walletRepository.findByIdForUpdate(UUID.fromString(walletRequestDto.getId()))
                .orElseThrow(() -> new EntityNotFoundException("Wallet not found by id: " + walletRequestDto.getId()));
        switch (walletRequestDto.getOpType()){
            case DEPOSIT -> walletOperations.deposit(wallet, walletRequestDto.getAmount());
            case WITHDRAW -> walletOperations.withdraw(wallet, walletRequestDto.getAmount());
        }
        wallet.setModifiedAt(ZonedDateTime.now());
        walletRepository.save(wallet);
        return walletMapper.toDto(wallet);
    }

}
