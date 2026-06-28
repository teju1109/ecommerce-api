package com.teju.ecommerceapi.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.teju.ecommerceapi.entity.Customer;
import com.teju.ecommerceapi.exception.ResourceNotFoundException;
import com.teju.ecommerceapi.repository.CustomerRepository;
import com.teju.ecommerceapi.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with ID : " + id));
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with ID : " + id));

        existingCustomer.setCustomerName(customer.getCustomerName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhoneNumber(customer.getPhoneNumber());
        existingCustomer.setAddress(customer.getAddress());

        return customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found with ID : " + id));

        customerRepository.delete(customer);
    }

    // Derived Query
    @Override
    public List<Customer> getCustomersByName(String customerName) {
        return customerRepository.findByCustomerName(customerName);
    }

    // JPQL Query
    @Override
    public Customer getCustomerByEmail(String email) {
        return customerRepository.findCustomerByEmail(email);
    }

    // Custom JPQL Query
    @Override
    public List<Customer> searchCustomers(String name) {
        return customerRepository.searchCustomers(name);
    }

    // Pagination & Sorting
    @Override
    public Page<Customer> getCustomersWithPagination(int page, int size, String sortBy) {

        return customerRepository.findAll(
                PageRequest.of(page, size, Sort.by(sortBy).ascending()));

    }

}