package edu.eshop.service;

import edu.eshop.dto.Customer;

import java.util.List;

public interface CustomerService {
    boolean newCustomer(Customer customer);
    List<Customer> allCustomer();
}
