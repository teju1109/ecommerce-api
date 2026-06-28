package com.teju.ecommerceapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.teju.ecommerceapi.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}