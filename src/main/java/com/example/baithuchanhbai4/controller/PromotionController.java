package com.example.baithuchanhbai4.controller;

import com.example.baithuchanhbai4.dto.ApplyPromoRequestDTO;
import com.example.baithuchanhbai4.dto.PromoRequestDTO;
import com.example.baithuchanhbai4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<?> createPromotion(@Valid @RequestBody PromoRequestDTO request) {
        return ResponseEntity.ok(promotionService.createPromotion(
                request.getCode(),
                request.getDiscountPercent(),
                request.getIsActive()));
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyPromotion(@Valid @RequestBody ApplyPromoRequestDTO request) {
        return ResponseEntity.ok(promotionService.applyPromotion(
                request.getOrderId(),
                request.getPromoCode()));
    }
}
