package com.banking.statement_cmod_integration_service.service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.util.UUID;

@Service
@Slf4j
public class CmodIntegrationService {



    @Value("${cmod.storage-path}")
    private String storagePath;

    private File storageDir;

    @PostConstruct
    public void init() {
        // Absolute path to resources folder
        String resourcePath = new File("/home/saqeebkhan/Desktop/Banking/statement-cmod-integration-service/src/main/resources").getAbsolutePath();
        storageDir = new File(resourcePath, "cmod-storage");

        if (!storageDir.exists()) {
            boolean created = storageDir.mkdirs();
            if (created) {
                log.info("Created CMOD storage folder at {}", storageDir.getAbsolutePath());
            } else {
                log.error("Failed to create CMOD storage folder at {}", storageDir.getAbsolutePath());
            }
        } else {
            log.info("CMOD storage folder already exists at {}", storageDir.getAbsolutePath());
        }
    }


    /**
     * Archive PDF bytes and return a generated ID
     */
    public String archive(byte[] pdfBytes, String accountNumber) {
        try {
            String id = UUID.randomUUID().toString();
            File pdfFile = new File(storageDir, id + ".pdf");

            try (FileOutputStream fos = new FileOutputStream(pdfFile)) {
                fos.write(pdfBytes);
            }

            log.info("Archived PDF for account {} with ID {}", accountNumber, id);
            return id;
        } catch (Exception e) {
            throw new RuntimeException("Failed to archive PDF", e);
        }
    }

    /**
     * Retrieve PDF bytes by ID
     */
    public byte[] retrieve(String id) {
        try {
            File pdfFile = new File(storageDir, id + ".pdf");
            if (!pdfFile.exists()) {
                throw new RuntimeException("PDF not found for ID: " + id);
            }
            return Files.readAllBytes(pdfFile.toPath());
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve PDF", e);
        }
    }
}
