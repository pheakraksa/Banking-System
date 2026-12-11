package com.example.banking.dto;

import com.example.banking.model.Customer;
import lombok.Builder;

@Builder
public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phone
) {
    public static CustomerResponse FromEntity(Customer customer){
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone()
        );
    }
}
