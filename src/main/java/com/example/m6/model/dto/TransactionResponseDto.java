package com.example.m6.model.dto;

import com.example.m6.model.entity.TransactionType;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;

@Builder

/**
 * A DTO used to provide information
 * about a specific atomic transaction
 *
 * For more complex operations that combine multiple transactions,
 * separate DTOs can be created, for example: TransferResponseDto
 */
public record TransactionResponseDto (
    Long id,
    Long accountId,
    TransactionType type,
    BigDecimal amount,
    Instant createdAt,
    String note
) {
}
