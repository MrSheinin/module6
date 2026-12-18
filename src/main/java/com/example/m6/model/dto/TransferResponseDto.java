package com.example.m6.model.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * A DTO used to provide information
 * about a transfer between two accounts.
 *
 * It logically encapsulates all the necessary details regarding the two atomic transactions:
 *      1) The debiting of funds from one account.
 *      2) The crediting of those funds to another.
 *
 * Unlike atomic transactions, it is not stored in memory and is used exclusively as a response.
 */
@Builder
public record TransferResponseDto(
        UUID id,
        Long fromAccountId,
        Long toAccountId,
        BigDecimal amount,
        Instant createdAt
    ) {
}
