package com.example.banking.controller;

import com.example.banking.model.Account;
import com.example.banking.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public Account crateAccount(@RequestBody Account account){
        return accountService.saveAccount(account);
    }

    @GetMapping
    public List<Account> getAll(){
        return accountService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Account> findById(@PathVariable Long id){
        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @RequestBody Account account){
         return accountService.updateAccount(id,account);
    }

    @DeleteMapping("/{id}")
    public String deletedAccount(@PathVariable Long id){
        return accountService.deletedAccount(id);
    }




}