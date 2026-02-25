package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final OrderRepo orderRepo;
    private final PaymentRepo paymentRepo;

    private Customer getCustomer(String email) {
        return customerRepo.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public OrderResponse placeOrder(String email, PlaceOrderRequest req) {
        Customer c = getCustomer(email);
        Product p = productRepo.findById(req.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        BigDecimal total = p.getPrice().multiply(BigDecimal.valueOf(req.getQuantity()));

        OrderEntity order = OrderEntity.builder()
                .customer(c)
                .product(p)
                .quantity(req.getQuantity())
                .orderDate(LocalDateTime.now())
                .orderValue(total)
                .orderStatus(OrderStatus.PLACED)
                .build();

        order = orderRepo.save(order);

        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .orderDate(order.getOrderDate())
                .orderValue(order.getOrderValue())
                .orderStatus(order.getOrderStatus())
                .productId(p.getProductId())
                .productName(p.getProductName())
                .quantity(order.getQuantity())
                .build();
    }

    public String pay(String email, PayRequest req) {
        Customer c = getCustomer(email);

        OrderEntity order = orderRepo.findById(req.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getCustomer().getCustomerId().equals(c.getCustomerId())) {
            throw new RuntimeException("Not your order");
        }

        Payment payment = Payment.builder()
                .order(order)
                .paymentDate(LocalDateTime.now())
                .amount(order.getOrderValue())
                .mode(req.getMode())
                .build();
        paymentRepo.save(payment);

        return "Payment successful (dummy).";
    }

    public OrderStatus status(String email, Long orderId) {
        Customer c = getCustomer(email);

        OrderEntity order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getCustomer().getCustomerId().equals(c.getCustomerId())) {
            throw new RuntimeException("Not your order");
        }

        return order.getOrderStatus();
    }
}