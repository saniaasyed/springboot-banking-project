package com.bank.bankingmanagementsystem.exception.customer;


public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
