package com.example.m6.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class User {
    Long id;
    String username;
    String passwordHash;
    Role role;
}
