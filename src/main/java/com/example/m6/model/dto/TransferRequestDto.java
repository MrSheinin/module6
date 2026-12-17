package com.example.m6.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransferRequestDto(
        Long accountId,
        @NotNull(message = "Transfer amount must not be null")
        @Positive(message = "Transfer amount must not be negative")
        BigDecimal amount,
        String note
    ) {
}
