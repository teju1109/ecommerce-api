package com.teju.ecommerceapi.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teju.ecommerceapi.entity.CartItem;
import com.teju.ecommerceapi.exception.ResourceNotFoundException;
import com.teju.ecommerceapi.repository.CartItemRepository;
import com.teju.ecommerceapi.service.CartItemService;

@Service
public class CartItemServiceImpl implements CartItemService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public CartItem addCartItem(CartItem cartItem) {
        return cartItemRepository.save(cartItem);
    }

    @Override
    public List<CartItem> getAllCartItems() {
        return cartItemRepository.findAll();
    }

    @Override
    public CartItem getCartItemById(Long id) {

        return cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart Item not found with ID : " + id));
    }

    @Override
    public CartItem updateCartItem(Long id, CartItem cartItem) {

        CartItem existingCartItem = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart Item not found with ID : " + id));

        existingCartItem.setQuantity(cartItem.getQuantity());
        existingCartItem.setShoppingCart(cartItem.getShoppingCart());
        existingCartItem.setProduct(cartItem.getProduct());

        return cartItemRepository.save(existingCartItem);
    }

    @Override
    public void deleteCartItem(Long id) {

        CartItem cartItem = cartItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cart Item not found with ID : " + id));

        cartItemRepository.delete(cartItem);
    }
}