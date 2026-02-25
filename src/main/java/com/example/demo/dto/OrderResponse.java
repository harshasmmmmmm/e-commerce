package com.example.demo.dto;

import com.example.demo.entity.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderResponse {
    private Long orderId;
    private LocalDateTime orderDate;
    private BigDecimal orderValue;
    private OrderStatus orderStatus;

    private Long productId;
    private String productName;
    private Integer quantity;
}