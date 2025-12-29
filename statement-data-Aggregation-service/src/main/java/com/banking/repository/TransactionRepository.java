package com.banking.repository;


import com.banking.model.AccountEntity;
import com.banking.model.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    /**
     * Fetches transactions for a specific account within a date range.
     * Order by date ascending to ensure the PDF statement reads chronologically.
     */
    List<TransactionEntity> findByAccountAndTransactionDateBetweenOrderByTransactionDateAsc(
            AccountEntity account,
            LocalDate startDate,
            LocalDate endDate
    );
}
