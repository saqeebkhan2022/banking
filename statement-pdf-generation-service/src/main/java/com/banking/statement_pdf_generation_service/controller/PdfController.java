package com.banking.statement_pdf_generation_service.controller;

import com.banking.statement_pdf_generation_service.service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/pdf")
@RequiredArgsConstructor
public class PdfController {

    private final PdfService pdfService;

    @PostMapping(value = "/generate", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generatePdf(@RequestBody Map<String, Object> data) {
        byte[] pdfBytes = pdfService.generatePdf(data);
        return ResponseEntity.ok()
                .header("Content-Disposition", "inline; filename=statement.pdf")
                .body(pdfBytes);
    }
}
