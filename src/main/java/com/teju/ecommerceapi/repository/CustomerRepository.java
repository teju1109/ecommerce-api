package com.teju.ecommerceapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.teju.ecommerceapi.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Derived Query
    List<Customer> findByCustomerName(String customerName);

    // JPQL Query
    @Query("SELECT c FROM Customer c WHERE c.email = :email")
    Customer findCustomerByEmail(@Param("email") String email);

    // Custom JPQL Query
    @Query("SELECT c FROM Customer c WHERE c.customerName LIKE %:name%")
    List<Customer> searchCustomers(@Param("name") String name);

}