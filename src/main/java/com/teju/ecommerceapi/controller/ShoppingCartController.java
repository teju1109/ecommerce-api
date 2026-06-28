package com.teju.ecommerceapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.teju.ecommerceapi.entity.ShoppingCart;
import com.teju.ecommerceapi.service.ShoppingCartService;

@RestController
@RequestMapping("/api/carts")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;

    @PostMapping
    public ShoppingCart addCart(@RequestBody ShoppingCart cart) {
        return shoppingCartService.addCart(cart);
    }

    @GetMapping
    public List<ShoppingCart> getAllCarts() {
        return shoppingCartService.getAllCarts();
    }

    @GetMapping("/{id}")
    public ShoppingCart getCartById(@PathVariable Long id) {
        return shoppingCartService.getCartById(id);
    }

    @PutMapping("/{id}")
    public ShoppingCart updateCart(@PathVariable Long id,
                                   @RequestBody ShoppingCart cart) {
        return shoppingCartService.updateCart(id, cart);
    }

    @DeleteMapping("/{id}")
    public String deleteCart(@PathVariable Long id) {

        shoppingCartService.deleteCart(id);

        return "Shopping Cart Deleted Successfully";
    }
}