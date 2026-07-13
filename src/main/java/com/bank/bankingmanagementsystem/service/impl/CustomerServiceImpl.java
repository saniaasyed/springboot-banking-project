package com.bank.bankingmanagementsystem.service.impl;

import com.bank.bankingmanagementsystem.dto.request.customer.CreateCustomerRequest;
import com.bank.bankingmanagementsystem.dto.request.customer.UpdateCustomerRequest;
import com.bank.bankingmanagementsystem.dto.response.customer.CustomerDeactivated;
import com.bank.bankingmanagementsystem.dto.response.customer.CustomerResponse;
import com.bank.bankingmanagementsystem.entity.Customer;
import com.bank.bankingmanagementsystem.exception.customer.CustomerAlreadyExistsException;
import com.bank.bankingmanagementsystem.exception.customer.CustomerNotFoundException;
import com.bank.bankingmanagementsystem.repository.CustomerRepository;
import com.bank.bankingmanagementsystem.service.CustomerService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerResponse registerCustomer(CreateCustomerRequest request) {

        if (customerRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new CustomerAlreadyExistsException("Email already exists");
        }

        if (customerRepository.findByPhone(request.getPhone()).isPresent()) {
            throw new CustomerAlreadyExistsException("Phone number already exists");
        }

        if (customerRepository.findByPanNumber(request.getPanNumber()).isPresent()) {
            throw new CustomerAlreadyExistsException("PAN number already exists");
        }

        Customer customer = new Customer();

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setPanNumber(request.getPanNumber());
        customer.setAddress(request.getAddress());

        Customer savedCustomer = customerRepository.save(customer);

        return new CustomerResponse(
                savedCustomer.getId(),
                savedCustomer.getName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhone(),
                savedCustomer.getDateOfBirth(),
                savedCustomer.getPanNumber(),
                savedCustomer.getAddress(),
                savedCustomer.isActive(),
                savedCustomer.getCreatedAt(),
                savedCustomer.getUpdatedAt()
        );
    }

    @Override
    public CustomerResponse getCustomerById(Long customerId) {
        Customer savedCustomer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found"));
     return new CustomerResponse(
             savedCustomer.getId(),
             savedCustomer.getName(),
             savedCustomer.getEmail(),
             savedCustomer.getPhone(),
             savedCustomer.getDateOfBirth(),
             savedCustomer.getPanNumber(),
             savedCustomer.getAddress(),
             savedCustomer.isActive(),
             savedCustomer.getCreatedAt(),
             savedCustomer.getUpdatedAt()
     );
    }

    @Override
    public CustomerResponse updateCustomerById(Long customerId, UpdateCustomerRequest request) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() ->
               new CustomerNotFoundException("Customer not found"));

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
         customerRepository.save(customer);
       return new CustomerResponse(
               customer.getId(),
               customer.getName(),
               customer.getEmail(),
               customer.getPhone(),
               customer.getDateOfBirth(),
               customer.getPanNumber(),
               customer.getAddress(),
               customer.isActive(),
               customer.getCreatedAt(),
               customer.getUpdatedAt()
       );
    }


    @Override
    public List<CustomerResponse> getAllCustomers() {
        List<Customer> rawRes=  customerRepository.findByActiveTrue();

        List<CustomerResponse> response = new ArrayList<CustomerResponse>();
        rawRes.forEach(savedCustomer->{
            response.add( new CustomerResponse(
                    savedCustomer.getId(),
                    savedCustomer.getName(),
                    savedCustomer.getEmail(),
                    savedCustomer.getPhone(),
                    savedCustomer.getDateOfBirth(),
                    savedCustomer.getPanNumber(),
                    savedCustomer.getAddress(),
                    savedCustomer.isActive(),
                    savedCustomer.getCreatedAt(),
                    savedCustomer.getUpdatedAt()
            ));
        });
        return response;
    }



    @Override
    public CustomerDeactivated deactivateCustomer(Long customerId) {
        Customer savedCustomer = customerRepository.findById(customerId).orElseThrow(()->new CustomerNotFoundException("Customer not found"));
        savedCustomer.setActive(false);
        customerRepository.save(savedCustomer);
        return  new CustomerDeactivated("Customer Deleted Successfully", LocalDateTime.now());
    }

    @Override
    public CustomerDeactivated deleteCustomer(Long customerId) {
        Customer savedCustomer = customerRepository.findById(customerId).orElseThrow(()->new CustomerNotFoundException("Customer not found"));
        customerRepository.deleteById(savedCustomer.getId());
        return  new CustomerDeactivated("Customer Deleted Successfully", LocalDateTime.now());
    }


}
