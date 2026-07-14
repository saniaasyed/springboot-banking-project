package com.bank.bankingmanagementsystem.service;

import com.bank.bankingmanagementsystem.dto.AccountRequest;
import com.bank.bankingmanagementsystem.dto.AccountResponse;

import java.util.List;

public interface AccountService {
    AccountResponse createAccount(AccountRequest accountRequest);

    AccountResponse getAccountById(String accountNumber);

    List<AccountResponse> getAllAccounts();

    AccountResponse updateAccount(Long id, AccountRequest accountRequest);

    void deleteAccount(Long id);
}
