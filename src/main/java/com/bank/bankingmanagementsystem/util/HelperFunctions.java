package com.bank.bankingmanagementsystem.util;

public class HelperFunctions {

    private String generateAccountNumber() {
        return String.valueOf(System.currentTimeMillis());
    }
}
