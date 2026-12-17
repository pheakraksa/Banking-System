package com.example.banking.service;

import com.example.banking.dto.AccountRequest;
import com.example.banking.dto.AccountResponse;
import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;
import com.example.banking.exception.DuplicateResourceException;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.model.Customer;
import com.example.banking.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public CustomerResponse saveCustomer(CustomerRequest customerRequest){
        if(customerRepository.existsByEmail(customerRequest.email())){
            throw new DuplicateResourceException("Email already exist: " + customerRequest.email());
        }

        Customer customer = new Customer();
        customer.setFullName(customerRequest.fullName());
        customer.setEmail(customerRequest.email());
        customer.setPhone(customerRequest.phone());

        return CustomerResponse.FromEntity(customerRepository.save(customer));
    }

    public List<CustomerResponse> getAll(){
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::FromEntity)
                .toList();
    }

    public CustomerResponse getCustomerById(Long id){
        return CustomerResponse.FromEntity(findCustomerOrThrow(id));
    }

    private Customer findCustomerOrThrow(Long id){
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest){
        Customer existedCustomer = findCustomerOrThrow(id);

        if(customerRepository.existsByEmailAndIdNot(customerRequest.email(), id)){
            throw new DuplicateResourceException("Email already existed: " + customerRequest.email());
        }
        existedCustomer.setFullName(customerRequest.fullName());
        existedCustomer.setEmail(customerRequest.email());
        existedCustomer.setPhone(customerRequest.phone());

        return CustomerResponse.FromEntity(customerRepository.save(existedCustomer));
    }

    public void deleteCustomer(Long id){
        Customer existedCustomer = findCustomerOrThrow(id);
        customerRepository.delete(existedCustomer);
    }

}
