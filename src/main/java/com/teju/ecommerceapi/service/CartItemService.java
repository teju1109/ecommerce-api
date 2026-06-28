package com.teju.ecommerceapi.service;

import java.util.List;

import com.teju.ecommerceapi.entity.CartItem;

public interface CartItemService {

    CartItem addCartItem(CartItem cartItem);

    List<CartItem> getAllCartItems();

    CartItem getCartItemById(Long id);

    CartItem updateCartItem(Long id, CartItem cartItem);

    void deleteCartItem(Long id);
}