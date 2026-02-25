package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CartUpdateRequest {
    @NotNull private Long productId;
    @Min(1) private Integer quantity;
}