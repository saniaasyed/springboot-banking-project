package com.bank.bankingmanagementsystem.dto;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AccountResponse {
    private Long id;
    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;
}
