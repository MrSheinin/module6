package com.example.m6.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransferRequestDto(
        @NotNull
        Long fromAccountId,
        @NotNull
        Long toAccountId,
        @NotNull(message = "Transfer amount must not be null")
        @Positive(message = "Transfer amount must be positive")
        BigDecimal amount,
        String note
    ) {
}
