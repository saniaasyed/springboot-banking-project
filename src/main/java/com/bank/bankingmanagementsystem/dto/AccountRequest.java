package com.bank.bankingmanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AccountRequest {
    private String accountHolderName;
    private String accountType;
    private Double balance;
}
