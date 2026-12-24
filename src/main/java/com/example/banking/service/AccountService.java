package com.example.banking.service;

import com.example.banking.dto.AccountRequest;
import com.example.banking.dto.AccountResponse;
import com.example.banking.exception.BusinessException;
import com.example.banking.exception.DuplicateResourceException;
import com.example.banking.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.banking.model.Account;
import com.example.banking.repository.AccountRepository;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse saveAccount(AccountRequest accountRequest){
        if(accountRepository.existsByAccountName(accountRequest.accountName())){
            throw new DuplicateResourceException("Account name already exists: "+ accountRequest.accountName());
        }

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

        if (accountRepository.existsByAccountNameAndIdNot(accountRequest.accountName(), id)){
            throw new DuplicateResourceException("Account name already exists: " + accountRequest.accountName());
        }
        existedAccount.setAccountName(accountRequest.accountName());
        existedAccount.setBalance(accountRequest.balance());

        return AccountResponse.FromEntity(accountRepository.save(existedAccount));

    }

    public void deleteAccount(Long id){
        Account existedAccount = findAccountOrThrow(id);
        if(existedAccount.getBalance().compareTo(BigDecimal.ZERO) > 0){
            throw new BusinessException("Cannot delete an account that still has money");
        }
        accountRepository.delete(existedAccount);
    }

    private Account findAccountOrThrow(Long id){
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }
}