package com.bank.bankingmanagementsystem.service;

import com.bank.bankingmanagementsystem.dto.request.customer.CreateCustomerRequest;

import com.bank.bankingmanagementsystem.dto.response.customer.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse registerCustomer(CreateCustomerRequest request);

    CustomerResponse getCustomerById(Long customerId);

    List<CustomerResponse> getAllCustomers();
    
    void deactivateCustomer(Long customerId);
}
