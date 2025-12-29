package com.banking.statement_orchestrator_service.dto;

import java.time.LocalDateTime;

public record StatementResponse(String statementId,
                                String status,
                                String downloadUrl,
                                LocalDateTime generatedAt) {
}
