package com.banking.statement_orchestrator_service.service;

import com.banking.statement_orchestrator_service.client.CmodIntegrationClient;
import com.banking.statement_orchestrator_service.client.DataAggregationClient;
import com.banking.statement_orchestrator_service.client.PdfGenerationClient;
import com.banking.statement_orchestrator_service.dto.StatementRequest;
import com.banking.statement_orchestrator_service.dto.StatementResponse;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ByteArrayResource;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class StatementOrchestratorService {

    private final DataAggregationClient dataClient;
    private final PdfGenerationClient pdfClient;
    private final CmodIntegrationClient cmodClient;

    /**
     * Coordinates the Statement Generation Flow:
     * 1. Auth check (handled by SecurityConfig & JWT)
     * 2. Fetch Transactions from Data Service
     * 3. Convert Data to PDF via PDF Service
     * 4. Archive PDF in IBM CMOD
     */
    @CircuitBreaker(name = "statementService", fallbackMethod = "handleFallback")
    public StatementResponse generateStatement(StatementRequest request) {
        log.info("Starting statement generation process for Account: {}", request.accountNumber());

        // Step 1: Fetch raw transaction data (returns as Object/JSON)
        log.info("[Step 1/3] Fetching transaction data...");
        Object txData = dataClient.fetchTransactions(
                request.customerId(),
                request.accountNumber(),
                request.startDate(),
                request.endDate()
        );
        log.info("-------------------------->{}",txData);

        // Step 2: Pass that data directly to the PDF generation service
        log.info("[Step 2/3] Sending data to PDF generator (iText/PDFBox)...");
        byte[] pdfBytes = pdfClient.generatePdf(txData);

        if (pdfBytes == null || pdfBytes.length == 0) {
            log.error("PDF generation returned empty content");
            throw new RuntimeException("PDF Generation failed");
        }

        // Step 3: Send the resulting bytes to IBM CMOD for archival
        log.info("[Step 3/3] Archiving PDF to IBM CMOD (Size: {} bytes)...", pdfBytes.length);
        String cmodId = cmodClient.archive(pdfBytes, request.accountNumber());

        log.info("Successfully completed orchestration. CMOD ID: {}", cmodId);

        return new StatementResponse(
                cmodId,
                "SUCCESS",
                "Statement generated and archived successfully in CMOD",
                LocalDateTime.now()
        );
    }

    /**
     * Fallback method for Resilience4j.
     * If any downstream service is down, this returns a graceful error to the user.
     */
    public StatementResponse handleFallback(StatementRequest request, Exception t) {
        log.error("CRITICAL: Statement flow failed for account: {}. Reason: {}",
                request.accountNumber(), t.getMessage());

        return new StatementResponse(
                null,
                "FAILED",
                "Service is temporarily unavailable. Error: " + t.getMessage(),
                LocalDateTime.now()
        );
    }


    public Resource getStatement(String customerId, String statementId) {
        log.info("Retrieving statement {} for customer {}", statementId, customerId);

        // Step 1: Request the file bytes from CMOD via the Integration Client
        byte[] pdfData = cmodClient.retrieve(statementId);

        if (pdfData == null || pdfData.length == 0) {
            // You should create a custom RuntimeException for 404s
            throw new RuntimeException("Statement not found in CMOD archive for ID: " + statementId);
        }

        // Step 2: Wrap in ByteArrayResource for the Controller
        return new ByteArrayResource(pdfData);
    }
}
