package com.example.banking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account saveAccount(Account account){
        return accountRepository.save(account);
    }

    public List<Account> getAll(){
        return accountRepository.findAll();
    }

}