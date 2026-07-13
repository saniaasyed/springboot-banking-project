package com.bank.bankingmanagementsystem.service;

import com.bank.bankingmanagementsystem.dto.request.customer.CreateCustomerRequest;

import com.bank.bankingmanagementsystem.dto.request.customer.UpdateCustomerRequest;
import com.bank.bankingmanagementsystem.dto.response.customer.CustomerDeactivated;
import com.bank.bankingmanagementsystem.dto.response.customer.CustomerResponse;

import java.util.List;

public interface CustomerService {

    CustomerResponse registerCustomer(CreateCustomerRequest request);

    CustomerResponse getCustomerById(Long customerId);
    CustomerResponse updateCustomerById(Long customerId, UpdateCustomerRequest request);
    List<CustomerResponse> getAllCustomers();

    CustomerDeactivated deactivateCustomer(Long customerId);
    CustomerDeactivated deleteCustomer(Long customerId);
}
