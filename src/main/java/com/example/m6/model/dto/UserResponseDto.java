package com.example.m6.model.dto;

import com.example.m6.model.entity.Role;

public record UserResponseDto(
        Long id,
        String username,
        Role role
    ) {
}
