package com.example.banking.dto;

public record CustomerRequest(
        String fullName,
        String email,
        String phone
) {
}
