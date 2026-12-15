package com.example.m6.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Transaction {
    Long id;
    Account account;
    TransactionType type;
    BigDecimal amount;
    LocalDateTime createdAt;
    String note;
}
