package com.bank.bankingmanagementsystem.service.impl;

import com.bank.bankingmanagementsystem.dto.*;
import com.bank.bankingmanagementsystem.entity.Account;
import com.bank.bankingmanagementsystem.entity.Transaction;
import com.bank.bankingmanagementsystem.enums.TransactionStatus;
import com.bank.bankingmanagementsystem.enums.TransactionType;
import com.bank.bankingmanagementsystem.exception.InsufficientBalanceException;
import com.bank.bankingmanagementsystem.exception.ResourceNotFoundException;
import com.bank.bankingmanagementsystem.repository.AccountRepository;
import com.bank.bankingmanagementsystem.repository.TransactionRepository;
import com.bank.bankingmanagementsystem.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    TransactionRepository transactionRepository;
    AccountRepository accRepository;


    public TransactionServiceImpl(TransactionRepository repository, AccountRepository accRepository) {
        this.transactionRepository = repository;
        this.accRepository = accRepository;
    }

    @Override
    @Transactional
    public TransactionResponse moneyDeposit(DepositRequest request) {

        Account account = accRepository
                .findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with account number: " + request.getAccountNumber()
                        ));

        BigDecimal updatedBalance = account.getBalance().add(request.getAmount());

        account.setBalance(updatedBalance);
        accRepository.save(account);
        Transaction transaction = Transaction.builder()
                .transactionReference(UUID.randomUUID().toString())
                .transactionType(TransactionType.DEPOSIT)
                .toAccount(account)
                .amount(request.getAmount())
                .balanceAfterTransaction(updatedBalance)
                .status(TransactionStatus.SUCCESS)
                .remarks(request.getRemarks())
                .build();

        transactionRepository.save(transaction);

        return TransactionResponse.builder()
                .transactionReference(transaction.getTransactionReference())
                .amount(transaction.getAmount())
                .updatedBalance(updatedBalance)
                .status(transaction.getStatus())
                .transactionTime(transaction.getCreatedAt())
                .build();

    }

    @Override
    @Transactional
    public TransactionResponse moneyWithdraw(WithdrawRequest request) {
        Account account = accRepository
                .findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with account number: " + request.getAccountNumber()
                        ));
        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new ResourceNotFoundException("Insufficient Balance");
        }

        BigDecimal updatedBalance = account.getBalance().subtract(request.getAmount());
        account.setBalance(updatedBalance);
        accRepository.save(account);
        Transaction transaction = Transaction.builder()
                .transactionReference(UUID.randomUUID().toString())
                .transactionType(TransactionType.WITHDRAWAL)
                .fromAccount(account)
                .amount(request.getAmount())
                .balanceAfterTransaction(updatedBalance)
                .status(TransactionStatus.SUCCESS)
                .remarks(request.getRemarks())
                .build();

        transactionRepository.save(transaction);

        return TransactionResponse.builder()
                .transactionReference(transaction.getTransactionReference())
                .amount(transaction.getAmount())
                .updatedBalance(updatedBalance)
                .status(transaction.getStatus())
                .transactionTime(transaction.getCreatedAt())
                .build();
    }

    @Transactional
    @Override
    public TransactionResponse transferFunds(TransferRequest request) {
        Account fromAccount = accRepository
                .findByAccountNumber(request.getFromAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "From Account not found with account number: " + request.getFromAccountNumber()
                        ));
        Account toAccount = accRepository
                .findByAccountNumber(request.getToAccountNumber())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "To Account not found with account number: " + request.getToAccountNumber()
                        ));


        if (fromAccount.getAccountNumber().equals(toAccount.getAccountNumber())) {
            throw new IllegalArgumentException(
                    "Source and destination account cannot be the same."
            );
        }

        if (fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance."
            );
        }

        BigDecimal updatedFromAccountBalance = fromAccount.getBalance().subtract(request.getAmount());
        fromAccount.setBalance(updatedFromAccountBalance);
        accRepository.save(fromAccount);
        BigDecimal updatedToAccountBalance = toAccount.getBalance().add(request.getAmount());
        toAccount.setBalance(updatedToAccountBalance);
        accRepository.save(toAccount);
        Transaction transaction = Transaction.builder()
                .transactionReference(UUID.randomUUID().toString())
                .transactionType(TransactionType.TRANSFER)
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .amount(request.getAmount())
                .balanceAfterTransaction(updatedFromAccountBalance)
                .status(TransactionStatus.SUCCESS)
                .remarks(request.getRemarks())
                .build();

        transactionRepository.save(transaction);

        return TransactionResponse.builder()
                .transactionReference(transaction.getTransactionReference())
                .amount(transaction.getAmount())
                .updatedBalance(updatedFromAccountBalance)
                .status(transaction.getStatus())
                .transactionTime(transaction.getCreatedAt())
                .build();

    }

    @Override
    public List<TransactionHistoryResponse> getTransactionHistory(String accountNumber) {
         accRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Account not found with account number: " + accountNumber
                        ));

        List<Transaction> transactionsList = transactionRepository.findAllByAccountNumber(accountNumber);

        return transactionsList.stream().map(transaction->TransactionHistoryResponse.builder().transactionReference(transaction.getTransactionReference())
                .transactionTime(transaction.getCreatedAt()).transactionType(transaction.getTransactionType())
                .fromAccountNumber( transaction.getFromAccount() != null
                        ? transaction.getFromAccount().getAccountNumber()
                        : null).toAccountNumber(transaction.getToAccount() != null
                        ? transaction.getToAccount().getAccountNumber()
                        : null)
                .amount(transaction.getAmount()).remarks(transaction.getRemarks()).status(transaction.getStatus()).build()).toList();
    }
}
