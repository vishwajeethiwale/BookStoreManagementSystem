package com.bookstore.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bookstore.dto.OrderRequest;
import com.bookstore.entity.OrderEntity;
import com.bookstore.entity.OrderStatus;
import com.bookstore.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public OrderEntity placeOrder(
            @RequestBody
            OrderRequest request,
            Principal principal) {

        return orderService.placeOrder(
                request,
                principal.getName());
    }

    @GetMapping
    public List<OrderEntity>
    getAllOrders() {

        return orderService
                .getAllOrders();
    }

    @GetMapping("/{id}")
    public OrderEntity
    getOrderById(
            @PathVariable Long id) {

        return orderService
                .getOrderById(id);
    }

    @PutMapping("/{id}/status")
    public OrderEntity
    updateStatus(
            @PathVariable Long id,
            @RequestParam
            OrderStatus status) {

        return orderService
                .updateOrderStatus(
                        id,
                        status);
    }
}