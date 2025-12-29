package com.banking.repository;


import com.banking.model.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<AccountEntity, String> {
    Optional<AccountEntity> findByAccountNumberAndCustomerId(String accountNumber, String customerId);
}
