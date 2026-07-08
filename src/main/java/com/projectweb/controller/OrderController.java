package com.projectweb.controller;

import com.projectweb.dto.ApiResponse;
import com.projectweb.entity.Order;
import com.projectweb.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(new ApiResponse(true, "Success", orders));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<ApiResponse> getOrdersByClientId(@PathVariable Integer clientId) {
        List<Order> orders = orderService.getOrdersByClientId(clientId);
        return ResponseEntity.ok(new ApiResponse(true, "Success", orders));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse> getOrdersByStatus(@PathVariable String status) {
        List<Order> orders = orderService.getOrdersByStatus(status);
        return ResponseEntity.ok(new ApiResponse(true, "Success", orders));
    }

    @GetMapping("/track")
    public ResponseEntity<ApiResponse> trackOrder(@RequestParam String nama, @RequestParam Integer idpesanan) {
        Optional<Order> order = orderService.trackOrder(nama, idpesanan);
        if (order.isPresent()) {
            return ResponseEntity.ok(new ApiResponse(true, "Order found", order.get()));
        }
        return ResponseEntity.ok(new ApiResponse(false, "Order not found", null));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createOrder(@RequestBody Order order) {
        Order saved = orderService.saveOrder(order);
        return ResponseEntity.ok(new ApiResponse(true, "Order created successfully", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateOrder(@PathVariable Integer id, @RequestBody Order order) {
        Optional<Order> existingOpt = orderService.getOrderById(id);
        if (existingOpt.isPresent()) {
            Order existing = existingOpt.get();
            // Update fields manually or just save directly (assuming DTO mapping later or full object sent)
            order.setIdpesanan(id);
            order.setDibuat(existing.getDibuat()); // preserve creation date
            Order updated = orderService.saveOrder(order);
            return ResponseEntity.ok(new ApiResponse(true, "Order updated", updated));
        }
        return ResponseEntity.ok(new ApiResponse(false, "Order not found", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteOrder(@PathVariable Integer id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok(new ApiResponse(true, "Order deleted", null));
    }
}
