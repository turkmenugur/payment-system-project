package com.paymentsystem.accountservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * This DTO (Data Transfer Object) represents a request to transfer funds between two accounts.
 * It encapsulates all the necessary information for a transfer transaction.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransferRequest {
    private String senderUserId;
    private String receiverUserId;
    private BigDecimal amount;
}
