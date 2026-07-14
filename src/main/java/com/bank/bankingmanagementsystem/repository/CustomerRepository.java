package com.bank.bankingmanagementsystem.repository;

import com.bank.bankingmanagementsystem.dto.CustomerResponseDTO;
import com.bank.bankingmanagementsystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);

    Optional<Customer> findByPhoneNumber(String phone);

    Optional<Customer> findByPanNumber(String panNumber);

}
