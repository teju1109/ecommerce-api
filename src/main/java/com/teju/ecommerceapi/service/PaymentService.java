package com.teju.ecommerceapi.service;

import java.util.List;

import com.teju.ecommerceapi.entity.Payment;

public interface PaymentService {

    Payment addPayment(Payment payment);

    List<Payment> getAllPayments();

    Payment getPaymentById(Long id);

    Payment updatePayment(Long id, Payment payment);

    void deletePayment(Long id);

}