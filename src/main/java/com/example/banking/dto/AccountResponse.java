package com.example.banking.dto;

import com.example.banking.model.Account;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record AccountResponse (
        Long id,
        String accountName,
        BigDecimal balance
){
    public static AccountResponse FromEntity(Account account){
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
