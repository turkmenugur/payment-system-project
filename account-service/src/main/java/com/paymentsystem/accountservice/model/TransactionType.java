package com.paymentsystem.accountservice.model;

/**
 * An enumeration (enum) representing the different types of financial transactions.
 * This ensures type safety and consistency when recording transactions.
 * Using an enum is a best practice for a fixed set of values like transaction types.
 */
public enum TransactionType {
    DEPOSIT, WITHDRAWAL, TRANSFER
}
