package com.paymentsystem.accountservice.controller;

import com.paymentsystem.accountservice.dto.TransferRequest;
import com.paymentsystem.accountservice.model.Account;
import com.paymentsystem.accountservice.model.Transaction;
import com.paymentsystem.accountservice.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * This class contains all REST API endpoints related to accounts.
 * It processes incoming HTTP requests and calls the AccountService for business logic.
 * Since central security (authentication) is handled by the Gateway,
 * this controller focuses solely on the business logic.
 */
@RestController
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<Account> createAccount(@PathVariable String userId){
        Account createdAccount =  accountService.createAccount(userId);
        return ResponseEntity.ok(createdAccount);
    }

    @GetMapping("/balance")
    public ResponseEntity<BigDecimal> getBalance(@RequestHeader("X-User-Id") String userId){
        BigDecimal balance = accountService.getBalance(userId);
        return ResponseEntity.ok(balance);
    }

    @PostMapping("/{userId}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable String userId, @RequestBody BigDecimal amount){
        Account account = accountService.deposit(userId, amount);
        return ResponseEntity.ok(account);
    }

    @PostMapping("/{userId}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String userId, @RequestBody BigDecimal amount){
        Account account = accountService.withdraw(userId, amount);
        return ResponseEntity.ok(account);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Account> transfer(@RequestBody TransferRequest transferRequest){
        Account updatedAccount = accountService.transfer(
                transferRequest.getSenderUserId(),
                transferRequest.getReceiverUserId(),
                transferRequest.getAmount()
        );

        return ResponseEntity.ok(updatedAccount);
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccount(){
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<Transaction>> getTransactions(@RequestHeader("X-User-Id") String userId){
        List<Transaction> transactions = accountService.getTransactionHistory(userId);
        return ResponseEntity.ok(transactions);
    }
}
