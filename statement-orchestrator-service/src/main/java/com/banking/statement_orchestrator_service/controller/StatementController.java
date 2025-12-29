package com.banking.statement_orchestrator_service.controller;

import com.banking.statement_orchestrator_service.dto.StatementRequest;
import com.banking.statement_orchestrator_service.dto.StatementResponse;
import com.banking.statement_orchestrator_service.service.StatementOrchestratorService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ByteArrayResource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/statements")
@RequiredArgsConstructor
public class StatementController {

    private final StatementOrchestratorService orchestratorService;

    @PostMapping("/generate")
    @PreAuthorize("hasAuthority('FACTOR_BEARER')")
    public ResponseEntity<StatementResponse> generate(@Valid @RequestBody StatementRequest request) {
        return ResponseEntity.ok(orchestratorService.generateStatement(request));
    }


    @GetMapping("/{customerId}/{statementId}")
    @PreAuthorize("hasAuthority('FACTOR_BEARER')")
    public ResponseEntity<Resource> retrieve(
            @PathVariable String customerId,
            @PathVariable String statementId) {

        Resource pdf = orchestratorService.getStatement(customerId, statementId);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                // 'inline' shows it in browser, 'attachment' downloads it
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"statement_" + statementId + ".pdf\"")
                .body(pdf);
    }
}
