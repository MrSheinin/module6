package com.example.m6.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDto(
        @NotBlank(message = "Username must not be blank")
        @Size(min = 2, max = 100, message = "Username must be between 2 and 100 characters")
        String username,

        //hashing will take place on the server side.
        @NotBlank(message = "Password must not be blank")
        @Size(min = 8, message = "Password must contain at least 8 characters.")
        String password
    ) {
}
