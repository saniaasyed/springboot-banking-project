package com.bank.bankingmanagementsystem.dto;

import com.bank.bankingmanagementsystem.enums.TransactionStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponse {
    private String transactionReference;
    private BigDecimal amount;
    private BigDecimal updatedBalance;

    private TransactionStatus status;
    private LocalDateTime transactionTime;
}
