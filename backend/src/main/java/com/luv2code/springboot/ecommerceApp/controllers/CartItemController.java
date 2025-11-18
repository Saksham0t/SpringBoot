package com.luv2code.springboot.ecommerceApp.controllers;

import com.luv2code.springboot.ecommerceApp.entity.CartItem;
import com.luv2code.springboot.ecommerceApp.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class CartItemController {

    @Autowired
    private CartItemService cartItemService;

    @GetMapping
    public List<CartItem> getAll() {
        return cartItemService.getAllItems();
    }

    @GetMapping("/{id}")
    public Optional<CartItem> getOne(@PathVariable String id) {
        return cartItemService.getOneItem(id);
    }

    @GetMapping(params = "productid")
    public Optional<CartItem> getbyId(@RequestParam("productid") String productId) {
        return cartItemService.getproductidItem(productId);
    }

    @PostMapping
    public CartItem create(@RequestBody CartItem cartItem) {
        return cartItemService.addCartItem(cartItem.getProductid(),1);
    }

    @PutMapping("/{id}")
    public CartItem update(@PathVariable String id, @RequestBody CartItem cartItem) {
        return cartItemService.updateQuantity(id, cartItem.getQuantity());
    }
    @PatchMapping("/{id}")
    public ResponseEntity<CartItem> patchCartItem(@PathVariable String id, @RequestBody Map<String, Object> updates) {
        CartItem updatedItem = cartItemService.patchItem(id, updates);
        return updatedItem != null ? ResponseEntity.ok(updatedItem) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        cartItemService.removeItem(id);
        return ResponseEntity.ok().build();
    }
}

