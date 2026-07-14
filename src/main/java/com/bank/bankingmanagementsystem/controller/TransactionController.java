package com.bank.bankingmanagementsystem.controller;

import com.bank.bankingmanagementsystem.dto.*;
import com.bank.bankingmanagementsystem.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit")
    public TransactionResponse depositMoney(@Valid @RequestBody DepositRequest request){
        return  transactionService.moneyDeposit(request);
    }
    @PostMapping("/withdraw")
    public TransactionResponse withdrawMoney(@Valid @RequestBody WithdrawRequest request){
        return  transactionService.moneyWithdraw(request);
    }

    @PostMapping("/transfer")
    public TransactionResponse transferMoney(@Valid @RequestBody TransferRequest request){
        return  transactionService.transferFunds(request);
    }

    @GetMapping("/account/{accountNumber}")
    public List<TransactionHistoryResponse> getTransactionHistory(@PathVariable String accountNumber){
        return  transactionService.getTransactionHistory(accountNumber);
    }
}
