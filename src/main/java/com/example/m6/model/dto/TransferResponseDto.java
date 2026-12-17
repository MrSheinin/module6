package com.example.m6.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferResponseDto(
        Long id,
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount,
        LocalDateTime createdAt,
        String note
    ) {
}
