package edu.eshop.service;

import edu.eshop.dto.Customer;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public interface CustomerService {
    boolean newCustomer(Customer customer);
    List<Customer> allCustomer();
    List<Customer> searchByName(String name);
    List<Customer> searchByAddress(String address);
}
