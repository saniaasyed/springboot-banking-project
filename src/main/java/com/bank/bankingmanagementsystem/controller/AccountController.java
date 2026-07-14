package com.bank.bankingmanagementsystem.controller;

import com.bank.bankingmanagementsystem.dto.AccountResponse;
import com.bank.bankingmanagementsystem.dto.AccountRequest;
import com.bank.bankingmanagementsystem.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/accounts")

public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse createAccount(@RequestBody AccountRequest accountRequest ){
        return accountService.createAccount(accountRequest);
    }

    @GetMapping("/{accountNumber}")
    public AccountResponse getAccountById(@PathVariable String accountNumber){
        return accountService.getAccountById(accountNumber);
    }

    @GetMapping
    List<AccountResponse> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @PutMapping("/{id}")
    public AccountResponse updateAccount(@PathVariable Long id,
                                         @RequestBody AccountRequest accountRequest) {
        return accountService.updateAccount(id, accountRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
    }

}
