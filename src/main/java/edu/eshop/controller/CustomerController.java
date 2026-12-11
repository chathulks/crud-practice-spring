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

    @GetMapping("/search-by-name")
    public List<Customer> searchByName(@RequestParam(name = "name") String name){
        return service.searchByName(name);
    }

    @GetMapping("/search-by-address")
    public List<Customer> searchByAddress(@RequestParam(name = "address") String address){
        return service.searchByAddress(address);
    }

}
