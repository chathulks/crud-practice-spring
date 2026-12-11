package edu.eshop.util;

import edu.eshop.dto.Customer;

import java.util.List;

public interface CrudRepository <T,ID>{

    void save(T t);

    List<T> allCustomer();

    void update(T t);

    void deleteById(ID id);

    T getById(ID id);

}
