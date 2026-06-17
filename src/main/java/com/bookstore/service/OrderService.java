package com.bookstore.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.dto.OrderItemRequest;
import com.bookstore.dto.OrderRequest;
import com.bookstore.entity.*;
import com.bookstore.repository.*;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    public OrderEntity placeOrder(
            OrderRequest request,
            String email) {

        UserEntity user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        OrderEntity order =
                new OrderEntity();

        order.setOrderDate(
                LocalDateTime.now());

        order.setOrderStatus(
                OrderStatus.PENDING);

        order.setPaymentStatus(
                PaymentStatus.PENDING);

        List<OrderItem> items =
                new ArrayList<>();

        double total = 0;

        for (OrderItemRequest itemRequest
                : request.getBooks()) {

            BookEntity book =
                    bookRepository
                            .findById(
                                    itemRequest
                                            .getBookId())
                            .orElseThrow();

            OrderItem item =
                    new OrderItem();

            item.setBook(book);
            item.setQuantity(
                    itemRequest
                            .getQuantity());

            double price =
                    book.getPrice()
                            * itemRequest
                            .getQuantity();

            item.setPrice(price);
            item.setOrder(order);

            total += price;

            items.add(item);
        }

        order.setItems(items);
        order.setTotalPrice(total);
        order.setUser(user);

        return orderRepository
                .save(order);
    }

    public List<OrderEntity>
    getAllOrders() {

        return orderRepository.findAll();
    }

    public OrderEntity
    getOrderById(Long id) {

        return orderRepository
                .findById(id)
                .orElseThrow(
                        () ->
                                new RuntimeException(
                                        "Order not found"));
    }

    public OrderEntity
    updateOrderStatus(
            Long id,
            OrderStatus status) {

        OrderEntity order =
                orderRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new RuntimeException(
                                                "Order not found"));

        order.setOrderStatus(status);

        return orderRepository
                .save(order);
    }
}