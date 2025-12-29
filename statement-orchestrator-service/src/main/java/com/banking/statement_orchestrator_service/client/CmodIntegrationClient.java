package com.banking.statement_orchestrator_service.client;



import com.banking.statement_orchestrator_service.config.FeignClientInterceptor;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "statement-cmod-integration-service", configuration = FeignClientInterceptor.class)
public interface CmodIntegrationClient {

    @PostMapping(value = "/api/v1/cmod/archive", consumes = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    String archive(@RequestBody byte[] pdfContent, @RequestParam("accountNumber") String accountNumber);

    // NEW: Fetch the PDF from CMOD
    @GetMapping(value = "/api/v1/cmod/retrieve/{statementId}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    byte[] retrieve(@PathVariable("statementId") String statementId);
}
