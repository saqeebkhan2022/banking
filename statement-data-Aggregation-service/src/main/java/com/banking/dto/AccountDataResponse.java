package com.banking.dto;

import java.util.List;

public record AccountDataResponse(String accountNumber,
                                  String accountHolderName,
                                  List<TransactionDTO> transactions,
                                  Double openingBalance,
                                  java.math.BigDecimal closingBalance) {
}
