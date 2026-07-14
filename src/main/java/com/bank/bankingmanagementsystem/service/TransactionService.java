package com.bank.bankingmanagementsystem.service;

import com.bank.bankingmanagementsystem.dto.*;

import java.util.List;

public interface TransactionService {

    TransactionResponse moneyDeposit(DepositRequest request);

    TransactionResponse moneyWithdraw(WithdrawRequest request);

    TransactionResponse transferFunds(TransferRequest request);


    List<TransactionHistoryResponse> getTransactionHistory(String accountNumber);
}
