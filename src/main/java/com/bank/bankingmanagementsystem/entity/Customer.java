package com.bank.bankingmanagementsystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false, unique = true)
    private String panNumber;

    private String address;

    private LocalDate dateOfBirth;

    private LocalDateTime createdAt;


    // if we don't use mappedBy, then Hibernate thinks 2 diff relation and creates extra table like customer_account
    // use existing customer_id inside accounts
    @OneToMany(mappedBy = "customer")
    private List<Account> accounts;
}