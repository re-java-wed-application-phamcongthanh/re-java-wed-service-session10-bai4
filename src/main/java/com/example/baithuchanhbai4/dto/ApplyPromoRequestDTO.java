package com.example.baithuchanhbai4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromoRequestDTO {
    @NotNull(message = "Order ID is required")
    private Long orderId;

    @NotBlank(message = "Promo code is required")
    private String promoCode;
}
