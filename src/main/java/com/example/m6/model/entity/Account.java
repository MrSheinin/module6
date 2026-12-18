package com.example.m6.model.entity;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Account {
    private Long id;
    private String iban;
    private String ownerName;
    private BigDecimal balance;
}
