package com.bank.bankingmanagementsystem.controller;

import com.bank.bankingmanagementsystem.dto.request.customer.CreateCustomerRequest;
import com.bank.bankingmanagementsystem.dto.request.customer.UpdateCustomerRequest;
import com.bank.bankingmanagementsystem.dto.response.customer.CustomerDeactivated;
import com.bank.bankingmanagementsystem.dto.response.customer.CustomerResponse;
import com.bank.bankingmanagementsystem.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> registerCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {

        CustomerResponse response = customerService.registerCustomer(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CustomerResponse>> getAllCustomers(){
       List<CustomerResponse>  response = customerService.getAllCustomers();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long customerId) {

        CustomerResponse response = customerService.getCustomerById(customerId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<CustomerDeactivated> deActivateCustomer(@PathVariable Long customerId){

        CustomerDeactivated response = customerService.deactivateCustomer(customerId);

        return  ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @DeleteMapping("/{customerId}/permanent")
    public ResponseEntity<CustomerDeactivated> deleteCustomer(@PathVariable Long customerId){

        CustomerDeactivated response = customerService.deleteCustomer(customerId);

        return  ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long customerId, @RequestBody UpdateCustomerRequest request) {

        CustomerResponse response = customerService.updateCustomerById(customerId,request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
