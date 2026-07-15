package com.bank.bankingmanagementsystem.service;

import com.bank.bankingmanagementsystem.dto.AccountRequestDTO;
import com.bank.bankingmanagementsystem.dto.AccountResponseDTO;

import java.util.List;

public interface AccountService {

    AccountResponseDTO createAccount(AccountRequestDTO requestDTO);

    List<AccountResponseDTO> getAllAccounts();

    AccountResponseDTO getAccountById(Long accountId);

}