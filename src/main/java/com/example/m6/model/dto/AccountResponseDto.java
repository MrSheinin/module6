package com.example.m6.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountResponseDto(
        Long id,
        String ownerName,
        String iban,
        BigDecimal balance
    ) {
}
