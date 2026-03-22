package org.example.walletapp.dto;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import org.example.walletapp.entity.OpType;
import org.hibernate.validator.constraints.UUID;

import java.math.BigDecimal;

public class WalletRequestDto {

        @UUID
        @NotNull
        String id;
        @NotNull
        @Enumerated
        OpType opType;
        @NotNull
        @DecimalMin(value = "0.1")
        BigDecimal amount;
        public WalletRequestDto(String id, OpType opType, BigDecimal amount) {
                this.id = id;
                this.opType = opType;
                this.amount = amount;
        }

        public String getId() {
                return id;
        }

        public OpType getOpType() {
                return opType;
        }

        public BigDecimal getAmount() {
                return amount;
        }
}
