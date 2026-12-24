package com.example.banking.repository;
import com.example.banking.dto.AccountResponse;
import com.example.banking.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> { @Override

    Optional<Account> findById(Long id);
    boolean existsByAccountName(String accountName);
    boolean existsByAccountNameAndIdNot(String accountName, Long id);
}
