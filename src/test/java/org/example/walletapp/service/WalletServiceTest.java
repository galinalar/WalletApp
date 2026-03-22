package org.example.walletapp.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.walletapp.dto.WalletRequestDto;
import org.example.walletapp.dto.WalletResponseDto;
import org.example.walletapp.entity.OpType;
import org.example.walletapp.entity.Wallet;
import org.example.walletapp.mapper.WalletMapper;
import org.example.walletapp.repository.WalletRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ContextConfiguration(classes = {WalletServiceImpl.class, WalletMapper.class})
class WalletServiceTest {

    @Autowired
    private WalletService service;
    private WalletRepository repository;
    private WalletMapper mapper;
    private WalletOpImpl walletOp = new WalletOpImpl();
    @BeforeEach
    public void setUp() {
        repository = Mockito.mock(WalletRepository.class);
        mapper = Mockito.mock(WalletMapper.class);
        service = new WalletServiceImpl(repository, mapper, walletOp);

    }
    @Test
    void getWalletSuccess() {
        String id = "b96f53b7-152e-4511-81e6-aae3d8734fe3";
        WalletResponseDto responseDto = new WalletResponseDto(id, BigDecimal.valueOf(1111.11));
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(1111.11));
        wallet.setId(UUID.fromString(id));

        when(repository.findById(UUID.fromString(id))).thenReturn(Optional.of(wallet));
        when(mapper.toDto(wallet)).thenReturn(responseDto);

        WalletResponseDto actual = service.getWallet(id);
        assertEquals(responseDto, actual);
    }

    @Test
    void getWalletNotFound() {
        String id = "b96f53b7-152e-4511-81e6-aae3d8734fe3";
        assertThrows(EntityNotFoundException.class, ()-> service.getWallet(id));
    }

    @Test
    void processTransactionDeposit() {
        String id = "b96f53b7-152e-4511-81e6-aae3d8734fe3";
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(1111.11));
        wallet.setId(UUID.fromString(id));
        WalletRequestDto requestDto = new WalletRequestDto(id, OpType.DEPOSIT,  BigDecimal.valueOf(11.11));

        when(repository.findByIdForUpdate(UUID.fromString(id))).thenReturn(Optional.of(wallet));

        wallet.setBalance(BigDecimal.valueOf(1122.22));
        WalletResponseDto responseDto = new WalletResponseDto(id, BigDecimal.valueOf(1122.22));

        when(mapper.toDto(wallet)).thenReturn(responseDto);

        WalletResponseDto actual = service.processTransaction(requestDto);
        assertEquals(responseDto, actual);
    }

    @Test
    void processTransactionWithdraw() {
        String id = "b96f53b7-152e-4511-81e6-aae3d8734fe3";
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(1111.11));
        wallet.setId(UUID.fromString(id));
        WalletRequestDto requestDto = new WalletRequestDto(id, OpType.WITHDRAW,  BigDecimal.valueOf(11.11));

        when(repository.findByIdForUpdate(UUID.fromString(id))).thenReturn(Optional.of(wallet));

        wallet.setBalance(BigDecimal.valueOf(1100.00));
        WalletResponseDto responseDto = new WalletResponseDto(id, BigDecimal.valueOf(1100.00));

        when(mapper.toDto(wallet)).thenReturn(responseDto);

        WalletResponseDto actual = service.processTransaction(requestDto);
        assertEquals(responseDto, actual);
    }

    @Test
    void processTransactionWithdrawLowBalance() {
        String id = "b96f53b7-152e-4511-81e6-aae3d8734fe3";
        Wallet wallet = new Wallet();
        wallet.setBalance(BigDecimal.valueOf(1.11));
        wallet.setId(UUID.fromString(id));
        WalletRequestDto requestDto = new WalletRequestDto(id, OpType.WITHDRAW,  BigDecimal.valueOf(11.11));

        when(repository.findByIdForUpdate(UUID.fromString(id))).thenReturn(Optional.of(wallet));

        assertThrows(IllegalArgumentException.class, ()-> service.processTransaction(requestDto));
    }

}