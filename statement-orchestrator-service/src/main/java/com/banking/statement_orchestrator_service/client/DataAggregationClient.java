package com.banking.statement_orchestrator_service.client;


import com.banking.statement_orchestrator_service.dto.StatementResponse;
import com.banking.statement_orchestrator_service.config.FeignClientInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@FeignClient(
        name = "statement-data-Aggregation-service",
        configuration = FeignClientInterceptor.class
)
public interface DataAggregationClient {

    @GetMapping("/api/v1/data/transactions")
    StatementResponse fetchTransactions(
            @RequestParam("customerId") String customerId,
            @RequestParam("accountNumber") String accountNumber,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    );

}

