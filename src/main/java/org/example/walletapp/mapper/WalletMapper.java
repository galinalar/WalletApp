package org.example.walletapp.mapper;

import org.example.walletapp.dto.WalletResponseDto;
import org.example.walletapp.entity.Wallet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WalletMapper {

    @Mapping(target = "walletId", source = "wallet.id")
    WalletResponseDto toDto(Wallet wallet);
}
