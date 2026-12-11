package edu.eshop.util;

import edu.eshop.dto.Customer;

import java.util.List;

public class UseCrudRepo implements CrudRepository<Customer,Integer>{
    @Override
    public void save(Customer customer) {

    }

    @Override
    public List<Customer> allCustomer() {
        return List.of();
    }

    @Override
    public void update(Customer customer) {

    }

    @Override
    public void deleteById(Integer integer) {

    }

    @Override
    public Customer getById(Integer integer) {
        return null;
    }
}
