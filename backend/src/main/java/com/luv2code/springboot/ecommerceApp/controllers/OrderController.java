package com.luv2code.springboot.ecommerceApp.controllers;

import com.luv2code.springboot.ecommerceApp.repository.OrderRepository;
import com.luv2code.springboot.ecommerceApp.dto.orderDTO;
import com.luv2code.springboot.ecommerceApp.entity.Order;
import com.luv2code.springboot.ecommerceApp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping
    public List<orderDTO> getAll() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public orderDTO getById(@PathVariable String id) {
        return orderService.getOrderById(id);
    }

    @PostMapping
    public ResponseEntity<orderDTO> createOrder(@RequestBody orderDTO dto) {
        Order order = orderService.mapOrderDTOToEntity(dto); // mapping DTO → entity
        Order saved = orderRepository.save(order);         // persist entity
        orderDTO response = orderService.mapOrderEntityToOrderDTO(saved); // entity → DTO
        return ResponseEntity.ok(response);                  // return clean response
    }


    @PutMapping("/{id}")
    public orderDTO update(@PathVariable String id, @RequestBody orderDTO dto) {
        Order order = orderService.mapOrderDTOToEntity(dto); // mapping DTO → entity
        Order saved = orderRepository.save(order);         // persist entity
        return orderService.mapOrderEntityToOrderDTO(saved);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok().build();
    }
}

