package com.teju.ecommerceapi.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.teju.ecommerceapi.entity.Customer;

public interface CustomerService {

    Customer addCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(Long id);

    Customer updateCustomer(Long id, Customer customer);

    void deleteCustomer(Long id);

    List<Customer> getCustomersByName(String customerName);

    Customer getCustomerByEmail(String email);

    List<Customer> searchCustomers(String name);

    Page<Customer> getCustomersWithPagination(int page, int size, String sortBy);

}