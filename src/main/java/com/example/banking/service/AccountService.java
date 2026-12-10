package com.example.banking.service;

import com.example.banking.dto.AccountRequest;
import com.example.banking.dto.AccountResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse saveAccount(AccountRequest accountRequest){
        Account account = new Account();
        account.setAccountName(accountRequest.accountName());
        account.setBalance(accountRequest.balance());
        return AccountResponse.FromEntity(accountRepository.save(account));
    }

    public List<AccountResponse> getAll(){
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::FromEntity)
                .toList();
    }

    public AccountResponse getAccountById(Long id){
        return AccountResponse.FromEntity(findAccountOrThrow(id));
    }

    public AccountResponse updateAccount(Long id, AccountRequest accountRequest){
        Account existedAccount = findAccountOrThrow(id);
        existedAccount.setAccountName(accountRequest.accountName());
        existedAccount.setBalance(accountRequest.balance());

        return AccountResponse.FromEntity(accountRepository.save(existedAccount));

    }

    public String deletedAccount(Long id){
        Account existedAccount = accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found with id: " + id));
        accountRepository.delete(existedAccount);

        return "Delete successfully";
    }

    private Account findAccountOrThrow(Long id){
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found with id: " + id));
    }
}