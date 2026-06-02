package com.example.baithuchanhbai4.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PromoRequestDTO {
    @NotBlank(message = "Promo code is required")
    private String code;

    @NotNull(message = "Discount percent is required")
    @Min(value = 1, message = "Discount percent must be at least 1")
    @Max(value = 100, message = "Discount percent cannot exceed 100")
    private Integer discountPercent;

    @NotNull(message = "isActive is required")
    private Boolean isActive;
}
