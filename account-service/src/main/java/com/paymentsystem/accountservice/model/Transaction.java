package com.paymentsystem.accountservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * This JPA Entity class represents a financial transaction.
 * It maps to the 'transactions' table in the database and stores details
 * about each deposit, withdrawal, or transfer.
 */
@Entity
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public String id;

    @Column(name = "account_id", nullable = false)
    public String accountId;

    @Column(name = "amount", nullable = false)
    public BigDecimal amount;

    @Column(name = "transaction_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @CreationTimestamp
    @Column(name = "timestampt", nullable = false, updatable = false)
    private LocalDateTime timestampt;
}
