package com.example.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

// Data the client sends when creating or updating an account (no id: the database generates it)
public record AccountRequest(
        @NotBlank(message = "Account number is required")
        String accountName,
        @NotBlank(message = "Balance is required")
        @PositiveOrZero(message = "Balance cannot be negative")
        BigDecimal balance
) {

}
