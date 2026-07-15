package com.bank.bankingmanagementsystem.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountResponseDTO {

    private Long accountId;

    private String accountNumber;

    private String accountType;

    private BigDecimal balance;

    private String status;

    private LocalDateTime createdAt;

    private Long customerId;

}