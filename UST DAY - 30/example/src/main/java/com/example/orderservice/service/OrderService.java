package com.example.orderservice.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    private final AtomicLong orderIdCounter = new AtomicLong(); 
    private final List<Order> conceptualOrders = new ArrayList<>(); 

    public Order createOrder(Order order) {
        if (order.getId() == null) {
            order.setId(orderIdCounter.incrementAndGet());
        }
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");
        orderRepository.save(order);
        conceptualOrders.add(order);
        System.out.println("Conceptual: Created order " + order.getId() + " for user " + order.getUserId());
        return order;
    }

    public Order getOrderById(Long orderId) {;
        return orderRepository.findById(orderId).orElse(null);
    }

    public Order updateOrderStatus(Long orderId, String newStatus) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isPresent()) {
            Order order = optionalOrder.get();
            order.setStatus(newStatus);
            orderRepository.save(order);
            System.out.println("Conceptual: Updated order " + orderId + " status to " + newStatus);
            return order;
        }
        return null; 
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public void cancelOrder(Long orderId) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isPresent()) {
            Order order = optionalOrder.get();
            order.setStatus("CANCELED");
            orderRepository.save(order);
            System.out.println("Conceptual: Canceled order " + orderId);
        }
    }
}
