package com.luv2code.springboot.ecommerceApp.service;

import com.luv2code.springboot.ecommerceApp.repository.ProductRepository;
import com.luv2code.springboot.ecommerceApp.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // GET: Fetch all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET: Fetch product by ID
    public Product getProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
    }

    // POST: Create a new product
    public Product createProduct(Product product) {
        if (productRepository.existsById(product.getId())) {
            throw new RuntimeException("Product with ID already exists: " + product.getId());
        }
        return productRepository.save(product);
    }

    // PUT: Update an existing product
    public Product updateProduct(String id, Product updatedProduct) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setImageURL(updatedProduct.getImageURL());

        return productRepository.save(existingProduct);
    }

    // DELETE: Remove a product by ID
    public void deleteProduct(String id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with ID: " + id);
        }
        productRepository.deleteById(id);
    }
}

