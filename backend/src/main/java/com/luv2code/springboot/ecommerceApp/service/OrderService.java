package com.luv2code.springboot.ecommerceApp.service;

import com.luv2code.springboot.ecommerceApp.repository.OrderProductRepository;
import com.luv2code.springboot.ecommerceApp.repository.OrderRepository;
import com.luv2code.springboot.ecommerceApp.repository.ProductRepository;
import com.luv2code.springboot.ecommerceApp.repository.UserRepository;
import com.luv2code.springboot.ecommerceApp.dto.OrderProductDTO;
import com.luv2code.springboot.ecommerceApp.dto.orderDTO;
import com.luv2code.springboot.ecommerceApp.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderProductRepository orderProductRepository;

    // GET: Fetch all orders
    public List<orderDTO> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(this::mapOrderEntityToOrderDTO)
                .collect(Collectors.toList());
    }
    // GET: Fetch order by ID
    public orderDTO getOrderById(String id) {
        Order order = orderRepository.findById(id).orElseThrow();
        return mapOrderEntityToOrderDTO(order);
    }

    // POST: Create a new order
    public Order createOrder(Order order) {
        Order item = new Order();
        User user = userRepository.findById(order.getUser().getId()).orElseThrow();
        item.setUser(user);

        item.setId(order.getId());
        item.setOrderStatus(order.getOrderStatus());
        item.setOrderDate(order.getOrderDate());
        item.setProducts(order.getProducts());
        item.setShippingAddress(order.getShippingAddress());
        item.setPaymentStatus(order.getPaymentStatus());
        item.setTotalPrice(order.getTotalPrice());
        item.setPaymentStatus(order.getPaymentStatus());
        item.setPaymentMethod(order.getPaymentMethod());

        return orderRepository.save(item);
    }

    // PUT: Update an existing order
    public Order updateOrder(String id, Order updatedOrder) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));

        existingOrder.setTotalPrice(updatedOrder.getTotalPrice());
        existingOrder.setOrderDate(updatedOrder.getOrderDate());
        existingOrder.setShippingAddress(updatedOrder.getShippingAddress());
        existingOrder.setOrderStatus(updatedOrder.getOrderStatus());
        existingOrder.setPaymentStatus(updatedOrder.getPaymentStatus());
        existingOrder.setPaymentMethod(updatedOrder.getPaymentMethod());

        // Optional: update products if needed
        return orderRepository.save(existingOrder);
    }

    // DELETE: Remove an order by ID
    public void deleteOrder(String id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with ID: " + id);
        }
        orderRepository.deleteById(id);
    }

    public orderDTO mapOrderEntityToOrderDTO(Order order) {
        orderDTO dto = new orderDTO();
        dto.setId(order.getId());
        dto.setUserId(order.getUser().getId());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setShippingAddress(order.getShippingAddress());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setOrderDate(order.getOrderDate());
        dto.setPaymentStatus(order.getPaymentStatus());
        dto.setPaymentMethod(order.getPaymentMethod());

        List<OrderProductDTO> productDTOs = order.getProducts().stream()
                .map(orderProduct -> {
                    OrderProductDTO pdto = new OrderProductDTO();
                    pdto.setProductid(orderProduct.getProductid());
                    pdto.setQuantity(orderProduct.getQuantity());
                    return pdto;
                })
                .collect(Collectors.toList());  // ✅ Use collect for Java <16

        dto.setProducts(productDTOs);
        return dto;
    }

    public Order mapOrderDTOToEntity(orderDTO dto) {
        Order order = new Order();

        order.setId(dto.getId());
        order.setOrderDate(dto.getOrderDate());
        order.setOrderStatus(dto.getOrderStatus());
        order.setShippingAddress(dto.getShippingAddress());
        order.setPaymentStatus(dto.getPaymentStatus());
        order.setPaymentMethod(dto.getPaymentMethod());
        order.setTotalPrice(dto.getTotalPrice());

        // Set user reference (assuming user is already in DB)
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + dto.getUserId()));
        order.setUser(user);

        // Map product DTOs to entity list
        List<OrderProduct> products = dto.getProducts().stream()
                .map(pdto -> {
                    OrderProduct product = new OrderProduct();
                    product.setProductid(pdto.getProductid());
                    product.setQuantity(pdto.getQuantity()); // ✅ set back-reference if bidirectional
                    return product;
                })
                .collect(Collectors.toList());

        order.setProducts(products);

        return order;
    }


}

