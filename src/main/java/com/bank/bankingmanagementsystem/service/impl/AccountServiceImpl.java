package com.bank.bankingmanagementsystem.service.impl;

import com.bank.bankingmanagementsystem.dto.AccountRequestDTO;
import com.bank.bankingmanagementsystem.dto.AccountResponseDTO;
import com.bank.bankingmanagementsystem.entity.Account;
import com.bank.bankingmanagementsystem.entity.Customer;
import com.bank.bankingmanagementsystem.repository.AccountRepository;
import com.bank.bankingmanagementsystem.repository.CustomerRepository;
import com.bank.bankingmanagementsystem.service.AccountService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    public AccountServiceImpl(CustomerRepository customerRepository,
                              AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponseDTO createAccount(AccountRequestDTO requestDTO) {

        // Step 1: Check whether customer exists
        Customer customer = customerRepository.findById(requestDTO.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        // Step 2: Create Account object
        Account account = Account.builder()
                .accountNumber(generateAccountNumber())
                .accountType(requestDTO.getAccountType())
                .balance(requestDTO.getInitialBalance())
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .customer(customer)
                .build();

        // Step 3: Save Account
        Account savedAccount = accountRepository.save(account);

        // Step 4: Return Response DTO
        return AccountResponseDTO.builder()
                .accountId(savedAccount.getAccountId())
                .accountNumber(savedAccount.getAccountNumber())
                .accountType(savedAccount.getAccountType())
                .balance(savedAccount.getBalance())
                .status(savedAccount.getStatus())
                .createdAt(savedAccount.getCreatedAt())
                .customerId(savedAccount.getCustomer().getCustomerId())
                .build();
    }

    @Override
    public List<AccountResponseDTO> getAllAccounts() {
        return null;
    }

    @Override
    public AccountResponseDTO getAccountById(Long accountId) {
        return null;
    }

    /**
     * Generates a unique account number.
     * For learning purposes only.
     * In real banking applications, account numbers
     * are generated using bank-specific algorithms.
     */
    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }
}