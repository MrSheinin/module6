package com.example.m6.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class Account {
    Long id;
    String iban;
    String ownerName;
    BigDecimal balance;
}
