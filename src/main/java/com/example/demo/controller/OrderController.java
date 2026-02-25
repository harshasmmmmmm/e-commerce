package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.entity.OrderStatus;
import com.example.demo.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/placeOrder")
    public OrderResponse placeOrder(Authentication auth, @Valid @RequestBody PlaceOrderRequest req) {
        return orderService.placeOrder(auth.getName(), req);
    }

    @PostMapping("/pay")
    public String pay(Authentication auth, @Valid @RequestBody PayRequest req) {
        return orderService.pay(auth.getName(), req);
    }

    @GetMapping("/status")
    public OrderStatus status(Authentication auth, @RequestParam Long orderId) {
        return orderService.status(auth.getName(), orderId);
    }
}