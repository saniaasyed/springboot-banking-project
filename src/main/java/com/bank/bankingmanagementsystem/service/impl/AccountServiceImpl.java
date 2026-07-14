package com.bank.bankingmanagementsystem.service.impl;
//
//import com.bank.bankingmanagementsystem.entity.Account;
//import com.bank.bankingmanagementsystem.dto.AccountResponse;
//import com.bank.bankingmanagementsystem.dto.AccountRequest;
//import com.bank.bankingmanagementsystem.repository.AccountRepository;
//import com.bank.bankingmanagementsystem.service.AccountService;
//
//import org.springframework.stereotype.Service;
//import java.util.List;
//
//@Service
//public class AccountServiceImpl implements AccountService{
//    private final AccountRepository accountRepository;
//
//    public AccountServiceImpl(AccountRepository accountRepository){
//        this.accountRepository = accountRepository;
//    }
//
//    @Override
//    public AccountResponse createAccount(AccountRequest accountRequest ){
//        // Create a new Account entity
//        Account account = new Account();
//
//        // Set account details from request
//        account.setAccountHolderName(accountRequest.getAccountHolderName());
//        account.setAccountType(accountRequest.getAccountType());
//        account.setBalance(accountRequest.getBalance());
//
//        // Generate a simple account number
//        account.setAccountNumber("ACC" + System.currentTimeMillis());
//        // Save account to database
//        Account savedAccount = accountRepository.save(account);
//
//        // Convert Entity to Response DTO
//        AccountResponse response = new AccountResponse();
//
//        response.setId(savedAccount.getId());
//        response.setAccountHolderName(savedAccount.getAccountHolderName());
//        response.setAccountNumber(savedAccount.getAccountNumber());
//        response.setAccountType(savedAccount.getAccountType());
//        response.setBalance(savedAccount.getBalance());
//
//        return response;
//    }
//
//    @Override
//    public AccountResponse getAccountById(Long id){
//        Account account = accountRepository.findById(id).orElse(null);
//
//        if(account == null){
//            return null;
//        }
//        AccountResponse response = new AccountResponse();
//
//        response.setId(account.getId());
//        response.setAccountHolderName(account.getAccountHolderName());
//        response.setAccountNumber(account.getAccountNumber());
//        response.setAccountType(account.getAccountType());
//        response.setBalance(account.getBalance());
//
//        return response;
//    }
//
//    @Override
//    public List<AccountResponse> getAllAccounts() {
//       List <Account> accounts = accountRepository.findAll();
//       List <AccountResponse> responseList = new java.util.ArrayList<>();
//
//       for(Account account : accounts ){
//           AccountResponse response = new AccountResponse();
//
//           response.setId(account.getId());
//           response.setAccountHolderName(account.getAccountHolderName());
//           response.setAccountNumber(account.getAccountNumber());
//           response.setAccountType(account.getAccountType());
//           response.setBalance(account.getBalance());
//
//           responseList.add(response);
//       }
//       return responseList;
//    }
//
//    @Override
//    public AccountResponse updateAccount(Long id, AccountRequest accountRequest){
//        Account account = accountRepository.findById(id).orElse(null);
//
//        if(account == null){
//            return null;
//        }
//
//        account.setAccountHolderName(accountRequest.getAccountHolderName());
//        account.setAccountType(accountRequest.getAccountType());
//        account.setBalance(accountRequest.getBalance());
//
//        Account updatedAccount = accountRepository.save(account);
//
//        AccountResponse response = new AccountResponse();
//
//        response.setId(updatedAccount.getId());
//        response.setAccountNumber(updatedAccount.getAccountNumber());
//        response.setAccountHolderName(updatedAccount.getAccountHolderName());
//        response.setAccountType(updatedAccount.getAccountType());
//        response.setBalance(updatedAccount.getBalance());
//
//        return response;
//    }
//
//    @Override
//    public void deleteAccount(Long id){
//      Account account = accountRepository.findById(id).orElse(null);
//
//      if(account == null){
//          return;
//      }
//      accountRepository.delete(account);
//    }
//}

import com.bank.bankingmanagementsystem.dto.AccountRequest;
import com.bank.bankingmanagementsystem.dto.AccountResponse;
import com.bank.bankingmanagementsystem.entity.Account;
import com.bank.bankingmanagementsystem.entity.Customer;
import com.bank.bankingmanagementsystem.enums.AccountStatus;
import com.bank.bankingmanagementsystem.exception.ResourceNotFoundException;
import com.bank.bankingmanagementsystem.repository.AccountRepository;
import com.bank.bankingmanagementsystem.repository.CustomerRepository;
import com.bank.bankingmanagementsystem.service.AccountService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Service
public class AccountServiceImpl implements AccountService{
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private String generateAccountNumber() {
        return String.valueOf(System.currentTimeMillis());
    }
    public AccountServiceImpl(AccountRepository accountRepository,CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public AccountResponse createAccount(AccountRequest accountRequest) {
        Customer customer = customerRepository.findById(accountRequest.getCustomerId()).orElseThrow(()->new ResourceNotFoundException("Customer not found"));

        Account account = Account.builder().accountNumber(generateAccountNumber()).accountType(accountRequest.getAccountType()).balance(accountRequest.getInitialDeposit()).status(AccountStatus.ACTIVE).customer(customer).build();
        Account savedAccount = accountRepository.save(account);

        return AccountResponse.builder()
                .id(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .customerId(customer.getCustomerId())
                .customerName(customer.getFirstName() + " " + customer.getLastName())
                .accountType(savedAccount.getAccountType())
                .balance(savedAccount.getBalance())
                .status(savedAccount.getStatus())
                .createdAt(savedAccount.getCreatedAt())
                .build();
    }

    @Override
    public AccountResponse getAccountById(String id) {
      Account account = accountRepository.findByAccountNumber(id).orElseThrow(()->new ResourceNotFoundException("Account not found"));

      return AccountResponse.builder().customerId(account.getCustomer().getCustomerId()).customerName(account.getCustomer().getFirstName()+" "+account.getCustomer().getLastName()).accountType(account.getAccountType()).accountNumber(account.getAccountNumber()).status(account.getStatus()).createdAt(account.getCreatedAt()).balance(account.getBalance()).build();

    }

    @Override
    public List<AccountResponse> getAllAccounts() {

        List<Account> accounts = accountRepository.findAll();

        return accounts.stream()
                .map(account -> AccountResponse.builder()
                        .id(account.getId())
                        .accountNumber(account.getAccountNumber())
                        .customerId(account.getCustomer().getCustomerId())
                        .customerName(account.getCustomer().getFirstName() + " " +
                                account.getCustomer().getLastName())
                        .accountType(account.getAccountType())
                        .balance(account.getBalance())
                        .status(account.getStatus())
                        .createdAt(account.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    public AccountResponse updateAccount(Long id, AccountRequest accountRequest) {
        return null;
    }

    @Override
    public void deleteAccount(Long id) {

    }
}
