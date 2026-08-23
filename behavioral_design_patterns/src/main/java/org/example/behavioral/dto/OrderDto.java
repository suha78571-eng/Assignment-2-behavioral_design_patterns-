package org.example.behavioral.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderDto {
    private Long id;

    @NotBlank(message = "customerName is required")
    private String customerName;

    private String status;

    @Positive(message = "totalAmount must be greater than zero")
    private double totalAmount;

    @NotBlank(message = "paymentMethod is required")
    private String paymentMethod;
}
