package com.banking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountEntity {
    @Id
    private String customerId;
    private String accountNumber;
    private String accountHolderName;
    @Column(precision = 15, scale = 2)
    private BigDecimal currentBalance;
    private String currency;

    @OneToMany(mappedBy = "account")
    private List<TransactionEntity> transactions;
}
