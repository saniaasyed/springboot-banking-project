package com.bank.bankingmanagementsystem.service.impl;

import com.bank.bankingmanagementsystem.entity.Account;
import com.bank.bankingmanagementsystem.dto.AccountResponse;
import com.bank.bankingmanagementsystem.dto.AccountRequest;
import com.bank.bankingmanagementsystem.repository.AccountRepository;
import com.bank.bankingmanagementsystem.service.AccountService;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService{
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponse createAccount(AccountRequest accountRequest ){
        // Create a new Account entity
        Account account = new Account();

        // Set account details from request
        account.setAccountHolderName(accountRequest.getAccountHolderName());
        account.setAccountType(accountRequest.getAccountType());
        account.setBalance(accountRequest.getBalance());

        // Generate a simple account number
        account.setAccountNumber("ACC" + System.currentTimeMillis());
        // Save account to database
        Account savedAccount = accountRepository.save(account);

        // Convert Entity to Response DTO
        AccountResponse response = new AccountResponse();

        response.setId(savedAccount.getId());
        response.setAccountHolderName(savedAccount.getAccountHolderName());
        response.setAccountNumber(savedAccount.getAccountNumber());
        response.setAccountType(savedAccount.getAccountType());
        response.setBalance(savedAccount.getBalance());

        return response;
    }

    @Override
    public AccountResponse getAccountById(Long id){
        Account account = accountRepository.findById(id).orElse(null);

        if(account == null){
            return null;
        }
        AccountResponse response = new AccountResponse();

        response.setId(account.getId());
        response.setAccountHolderName(account.getAccountHolderName());
        response.setAccountNumber(account.getAccountNumber());
        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());

        return response;
    }

    @Override
    public List<AccountResponse> getAllAccounts() {
       List <Account> accounts = accountRepository.findAll();
       List <AccountResponse> responseList = new java.util.ArrayList<>();

       for(Account account : accounts ){
           AccountResponse response = new AccountResponse();

           response.setId(account.getId());
           response.setAccountHolderName(account.getAccountHolderName());
           response.setAccountNumber(account.getAccountNumber());
           response.setAccountType(account.getAccountType());
           response.setBalance(account.getBalance());

           responseList.add(response);
       }
       return responseList;
    }

    @Override
    public AccountResponse updateAccount(Long id, AccountRequest accountRequest){
        Account account = accountRepository.findById(id).orElse(null);

        if(account == null){
            return null;
        }

        account.setAccountHolderName(accountRequest.getAccountHolderName());
        account.setAccountType(accountRequest.getAccountType());
        account.setBalance(accountRequest.getBalance());

        Account updatedAccount = accountRepository.save(account);

        AccountResponse response = new AccountResponse();

        response.setId(updatedAccount.getId());
        response.setAccountNumber(updatedAccount.getAccountNumber());
        response.setAccountHolderName(updatedAccount.getAccountHolderName());
        response.setAccountType(updatedAccount.getAccountType());
        response.setBalance(updatedAccount.getBalance());

        return response;
    }

    @Override
    public void deleteAccount(Long id){
      Account account = accountRepository.findById(id).orElse(null);

      if(account == null){
          return;
      }
      accountRepository.delete(account);
    }
}
