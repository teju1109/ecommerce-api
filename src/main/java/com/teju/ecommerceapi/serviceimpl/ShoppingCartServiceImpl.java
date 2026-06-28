package com.teju.ecommerceapi.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.teju.ecommerceapi.entity.ShoppingCart;
import com.teju.ecommerceapi.repository.ShoppingCartRepository;
import com.teju.ecommerceapi.service.ShoppingCartService;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {

    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    @Override
    public ShoppingCart addCart(ShoppingCart cart) {
        return shoppingCartRepository.save(cart);
    }

    @Override
    public List<ShoppingCart> getAllCarts() {
        return shoppingCartRepository.findAll();
    }

    @Override
    public ShoppingCart getCartById(Long id) {
        return shoppingCartRepository.findById(id).orElse(null);
    }

    @Override
    public ShoppingCart updateCart(Long id, ShoppingCart cart) {

        ShoppingCart existingCart = shoppingCartRepository.findById(id).orElse(null);

        if (existingCart != null) {

            existingCart.setCreatedDate(cart.getCreatedDate());
            existingCart.setStatus(cart.getStatus());
            existingCart.setCustomer(cart.getCustomer());

            return shoppingCartRepository.save(existingCart);
        }

        return null;
    }

    @Override
    public void deleteCart(Long id) {
        shoppingCartRepository.deleteById(id);
    }
}