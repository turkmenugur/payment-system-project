package com.paymentsystem.accountservice.repository;

import com.paymentsystem.accountservice.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * This interface manages database operations for the Account entity.
 * By extending JpaRepository, we automatically get basic CRUD (Create, Read, Update, Delete)
 * operations without writing any boilerplate code.
 */
public interface AccountRepository extends JpaRepository<Account, String> {
    Optional<Account> findByUserId(String userId);
}