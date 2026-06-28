package com.teju.ecommerceapi.service;

import java.util.List;

import com.teju.ecommerceapi.entity.ShoppingCart;

public interface ShoppingCartService {

    ShoppingCart addCart(ShoppingCart cart);

    List<ShoppingCart> getAllCarts();

    ShoppingCart getCartById(Long id);

    ShoppingCart updateCart(Long id, ShoppingCart cart);

    void deleteCart(Long id);
}