package com.example.m6.model.dto;

import java.math.BigDecimal;

public record AccountResponseDto(
        Long id,
        String ownerName,
        String iban,
        BigDecimal balance
    ) {
}
