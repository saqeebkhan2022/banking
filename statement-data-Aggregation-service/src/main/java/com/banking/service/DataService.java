package com.banking.service;


import com.banking.dto.AccountDataResponse;
import com.banking.dto.TransactionDTO;
import com.banking.model.AccountEntity;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DataService {
    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;

    @Transactional(readOnly = true)
    public AccountDataResponse getStatementData(String customerId, String accNo, LocalDate start, LocalDate end) {
        AccountEntity account = accountRepo.findByAccountNumberAndCustomerId(accNo, customerId)
                .orElseThrow(() -> new RuntimeException("Account not found for Customer: " + customerId));

        List<TransactionDTO> txs = txRepo.findByAccountAndTransactionDateBetweenOrderByTransactionDateAsc(account, start, end)
                .stream()
                .map(t -> new TransactionDTO(t.getTransactionDate(), t.getDescription(), t.getAmount(), t.getType()))
                .toList();

        return new AccountDataResponse(accNo, account.getAccountHolderName(), txs, 0.0, account.getCurrentBalance());
    }
}
