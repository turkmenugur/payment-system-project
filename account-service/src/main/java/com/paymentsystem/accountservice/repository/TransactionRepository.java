package com.paymentsystem.accountservice.repository;

import com.paymentsystem.accountservice.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * This interface manages database operations for the Transaction entity.
 * By extending JpaRepository, it automatically gets basic CRUD operations.
 */
public interface TransactionRepository extends JpaRepository<Transaction, String> {
    List<Transaction> findByAccountId(String accountId);
}
