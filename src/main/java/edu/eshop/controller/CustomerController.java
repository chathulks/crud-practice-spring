package edu.eshop.controller;

import edu.eshop.dto.Customer;
import edu.eshop.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/cus")
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService service;

    @PostMapping
    public boolean newCustomer(@RequestBody Customer customer){
        return service.newCustomer(customer);
    }

    @GetMapping("/all-customer")
    public List<Customer> allCustomer(){
        return service.allCustomer();
    }

}
