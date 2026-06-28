package com.teju.ecommerceapi.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teju.ecommerceapi.entity.OrderItem;
import com.teju.ecommerceapi.exception.ResourceNotFoundException;
import com.teju.ecommerceapi.repository.OrderItemRepository;
import com.teju.ecommerceapi.service.OrderItemService;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public OrderItem addOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }

    @Override
    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    @Override
    public OrderItem getOrderItemById(Long id) {

        return orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order Item not found with ID : " + id));
    }

    @Override
    public OrderItem updateOrderItem(Long id, OrderItem orderItem) {

        OrderItem existingOrderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order Item not found with ID : " + id));

        existingOrderItem.setQuantity(orderItem.getQuantity());
        existingOrderItem.setPrice(orderItem.getPrice());
        existingOrderItem.setOrder(orderItem.getOrder());
        existingOrderItem.setProduct(orderItem.getProduct());

        return orderItemRepository.save(existingOrderItem);
    }

    @Override
    public void deleteOrderItem(Long id) {

        OrderItem orderItem = orderItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order Item not found with ID : " + id));

        orderItemRepository.delete(orderItem);
    }

}