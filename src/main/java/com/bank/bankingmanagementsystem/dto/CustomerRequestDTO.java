package com.bank.bankingmanagementsystem.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerRequestDTO {

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String panNumber;

    private String address;

    private LocalDate dateOfBirth;
}