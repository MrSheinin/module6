package com.example.m6.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AccountRequestDto(
        @NotBlank(message = "Owner name must not be blank")
        @Size(min = 2, max = 100, message = "Owner name must be between 2 and 100 characters")
        String ownerName
    ) {
}
