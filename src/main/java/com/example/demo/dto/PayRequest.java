package com.example.demo.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PayRequest {
    @NotNull private Long orderId;
    @NotBlank private String mode;
}