package com.bank.bankingmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    //salary.saving.current
    @Column(nullable = false)
    private String accountType;

    // PTBN : always use bigdecimal instead of double
    @Column(nullable = false)
    private BigDecimal balance;

    // active, close, blocked
    @Column(nullable = false)
    private String status;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
