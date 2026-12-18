package com.example.banking.service;

import com.example.banking.dto.CustomerRequest;
import com.example.banking.dto.CustomerResponse;
import com.example.banking.exception.DuplicateResourceException;
import com.example.banking.exception.ResourceNotFoundException;
import com.example.banking.model.Customer;
import com.example.banking.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public CustomerResponse saveCustomer(CustomerRequest customerRequest){
        String normalizeEmail = customerRequest.email().toLowerCase().trim();
        if(customerRepository.existsByEmail(normalizeEmail)){
            throw new DuplicateResourceException("Email already exists: " + normalizeEmail);
        }

        Customer customer = new Customer();
        customer.setFullName(customerRequest.fullName());
        customer.setEmail(normalizeEmail);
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
        String normalizeEmail = customerRequest.email().toLowerCase().trim();

        if(customerRepository.existsByEmailAndIdNot(normalizeEmail, id)){
            throw new DuplicateResourceException("Email already exists: " + normalizeEmail);
        }
        existedCustomer.setFullName(customerRequest.fullName());
        existedCustomer.setEmail(normalizeEmail);
        existedCustomer.setPhone(customerRequest.phone());

        return CustomerResponse.FromEntity(customerRepository.save(existedCustomer));
    }

    public void deleteCustomer(Long id){
        Customer existedCustomer = findCustomerOrThrow(id);
        customerRepository.delete(existedCustomer);
    }

}
