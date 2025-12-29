package com.banking.statement_cmod_integration_service.controller;

import com.banking.statement_cmod_integration_service.service.CmodIntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cmod")
@RequiredArgsConstructor
public class CmodIntegrationController {

    private final CmodIntegrationService cmodService;

    @PostMapping("/archive")
    public ResponseEntity<String> archivePdf(
            @RequestBody byte[] pdfBytes,
            @RequestParam String accountNumber
    ) {
        String id = cmodService.archive(pdfBytes, accountNumber);
        return ResponseEntity.ok(id);
    }

    @GetMapping("/retrieve/{id}")
    public ResponseEntity<Resource> retrievePdf(@PathVariable String id) {
        byte[] pdfData = cmodService.retrieve(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(new ByteArrayResource(pdfData));
    }
}
