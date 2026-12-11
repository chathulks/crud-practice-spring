package edu.eshop.service.impl;

import edu.eshop.dto.Customer;
import edu.eshop.entity.CustomerEntity;
import edu.eshop.repository.CustomerRepository;
import edu.eshop.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerSereviceImpl implements CustomerService {

    final CustomerRepository repository;
    final ModelMapper modelMapper;

    @Override
    public boolean newCustomer(Customer customer) {

        CustomerEntity customerEntity = modelMapper.map(customer, CustomerEntity.class);
        repository.save(customerEntity);

        return true;
    }

    @Override
    public List<Customer> allCustomer() {

        List<CustomerEntity> customerEntityList = repository.findAll();
        ArrayList<Customer> customerArrayList = new ArrayList<>();

        customerEntityList.forEach(customerEntity -> customerArrayList.add(modelMapper.map(customerEntity, Customer.class)));

        return customerArrayList;

    }

    @Override
    public List<Customer> searchByName(String name) {
        List<CustomerEntity> customerEntityList = repository.findByName(name);
        ArrayList<Customer> customerArrayList = new ArrayList<>();

        customerEntityList.forEach(customerEntity -> customerArrayList.add(modelMapper.map(customerEntity, Customer.class)));

        return customerArrayList;
    }

    @Override
    public List<Customer> searchByAddress(String address) {
        List<CustomerEntity> customerEntityList = repository.findByAddress(address);
        ArrayList<Customer> customerArrayList = new ArrayList<>();

        customerEntityList.forEach(customerEntity -> customerArrayList.add(modelMapper.map(customerEntity, Customer.class)));

        return customerArrayList;
    }
}
