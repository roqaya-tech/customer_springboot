package com.emsi.project08.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.emsi.project08.entities.Customer;

@Service
public interface CustomerService {
    Customer saveCustomer(Customer customer);
    Customer updateCustomer(Customer customer);
    void deleteCustomer(Long id);
    Customer getCustomer(Long id);
    void deleteAllCustomers();
    List<Customer> getAllCustomers();
}
