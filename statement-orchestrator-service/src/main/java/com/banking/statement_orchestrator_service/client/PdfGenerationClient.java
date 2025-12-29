package com.banking.statement_orchestrator_service.client;

import com.banking.statement_orchestrator_service.config.FeignClientInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "statement-pdf-generation-service", configuration = FeignClientInterceptor.class)
public interface PdfGenerationClient {

    @PostMapping(value = "/api/v1/pdf/generate",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_PDF_VALUE)
    byte[] generatePdf(@RequestBody Object transactionData);
}
