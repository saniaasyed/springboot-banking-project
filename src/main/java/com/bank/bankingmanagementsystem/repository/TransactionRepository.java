package com.bank.bankingmanagementsystem.repository;

import com.bank.bankingmanagementsystem.entity.Account;
import com.bank.bankingmanagementsystem.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {

    @Query("""
SELECT t
FROM Transaction t
LEFT JOIN t.fromAccount fa
LEFT JOIN t.toAccount ta
WHERE fa.accountNumber = :accountNumber
   OR ta.accountNumber = :accountNumber
ORDER BY t.createdAt DESC
""")
    List<Transaction> findAllByAccountNumber(
            @Param("accountNumber") String accountNumber);
}
