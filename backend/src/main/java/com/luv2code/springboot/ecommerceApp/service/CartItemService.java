package com.luv2code.springboot.ecommerceApp.service;

import com.luv2code.springboot.ecommerceApp.repository.CartItemRepository;
import com.luv2code.springboot.ecommerceApp.repository.ProductRepository;
import com.luv2code.springboot.ecommerceApp.entity.CartItem;
import com.luv2code.springboot.ecommerceApp.entity.Product;
import jakarta.persistence.ManyToOne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class CartItemService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @ManyToOne
    private Product product;

    public CartItem addCartItem(String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = new CartItem();
        item.setId(UUID.randomUUID().toString());
        item.setProductid(productId);
        item.setQuantity(quantity);
        item.setTotalPrice(product.getPrice() * quantity);

        return cartItemRepository.save(item);
    }

    public List<CartItem> getAllItems() {
        return cartItemRepository.findAll();
    }

    public void removeItem(String cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    public CartItem updateQuantity(String cartItemId, int newQuantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setQuantity(newQuantity);
        item.setTotalPrice(product.getPrice() * newQuantity);

        return cartItemRepository.save(item);
    }

    public Optional<CartItem> getOneItem(String id) {
        return cartItemRepository.findById(id);
    }
    public Optional<CartItem> getproductidItem(String id) {
        return cartItemRepository.findByProductid(id);
    }

    public CartItem patchItem(String id, Map<String, Object> updates) {
        CartItem item = cartItemRepository.findById(id).orElse(null);
        if (item == null) return null;

        if (updates.containsKey("quantity")) {
            item.setQuantity((Integer) updates.get("quantity"));
        }
        if (updates.containsKey("totalPrice")) {
            item.setTotalPrice((Integer) updates.get("totalPrice"));
        }

        return cartItemRepository.save(item);
    }

}


