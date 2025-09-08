package com.paymentsystem.accountservice.service;

import com.paymentsystem.accountservice.model.Account;
import com.paymentsystem.accountservice.model.Transaction;
import com.paymentsystem.accountservice.model.TransactionType;
import com.paymentsystem.accountservice.repository.AccountRepository;
import com.paymentsystem.accountservice.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * This service class contains all the business logic for managing user accounts and financial transactions.
 * It coordinates with the repository layer to perform database operations and ensures data integrity.
 */
@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }


    public Account createAccount(String userId){
        Optional<Account> existingAccount = accountRepository.findByUserId(userId);
        if (existingAccount.isPresent()){
            throw new IllegalStateException("Account already exists for user: ");
        }

        Account newAccount = new Account();
        newAccount.setUserId(userId);
        newAccount.setBalance(BigDecimal.ZERO);

        return accountRepository.save(newAccount);
    }

    public BigDecimal getBalance(String userId){
        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("Account not found."));

        return account.getBalance();
    }

    @Transactional
    public Account deposit(String userId, BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("Account not found."));

        account.setBalance(account.getBalance().add(amount));

        Transaction transaction = Transaction.builder()
                .accountId(account.getId())
                .amount(amount)
                .transactionType(TransactionType.DEPOSIT)
                .build();
        transactionRepository.save(transaction);

        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(String userId, BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("Account not found."));

        if (account.getBalance().compareTo(amount) < 0 ){
            throw new IllegalStateException("Insufficient balance.");
        }

        account.setBalance(account.getBalance().subtract(amount));

        Transaction transaction = Transaction.builder()
                .accountId(account.getId())
                .amount(amount)
                .transactionType(TransactionType.WITHDRAWAL)
                .build();
        transactionRepository.save(transaction);

        return accountRepository.save(account);
    }

    @Transactional
    public Account transfer(String senderId, String receiverId, BigDecimal amount){
        Account senderAccount =  withdraw(senderId, amount);
        deposit(receiverId, amount);

        Transaction transferRecord = Transaction.builder()
                .accountId(senderAccount.getId())
                .amount(amount.negate())
                .transactionType(TransactionType.TRANSFER)
                .build();
        transactionRepository.save(transferRecord);

        return senderAccount;
    }

    public List<Transaction> getTransactionHistory(String userId) {

        Account account = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("Account not found for user:" + userId));

        return transactionRepository.findByAccountId(account.getId());
    }

}
