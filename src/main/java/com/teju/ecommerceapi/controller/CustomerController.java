package com.teju.ecommerceapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.teju.ecommerceapi.entity.Customer;
import com.teju.ecommerceapi.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {

        System.out.println("========== CUSTOMER DATA ==========");
        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Email         : " + customer.getEmail());
        System.out.println("Phone Number  : " + customer.getPhoneNumber());
        System.out.println("Address       : " + customer.getAddress());
        System.out.println("===================================");

        return customerService.addCustomer(customer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,
                                   @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "Customer Deleted Successfully";
    }

    @GetMapping("/name/{customerName}")
    public List<Customer> getCustomersByName(@PathVariable String customerName) {
        return customerService.getCustomersByName(customerName);
    }

    @GetMapping("/email/{email}")
    public Customer getCustomerByEmail(@PathVariable String email) {
        return customerService.getCustomerByEmail(email);
    }

    @GetMapping("/search/{name}")
    public List<Customer> searchCustomers(@PathVariable String name) {
        return customerService.searchCustomers(name);
    }

    @GetMapping("/pagination")
    public Page<Customer> getCustomersWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "customerName") String sortBy) {

        return customerService.getCustomersWithPagination(page, size, sortBy);
    }

}