package com.example.baithuchanhbai4.service;

import com.example.baithuchanhbai4.entity.Order;
import com.example.baithuchanhbai4.entity.Promotion;
import com.example.baithuchanhbai4.exception.BusinessException;
import com.example.baithuchanhbai4.repository.OrderRepository;
import com.example.baithuchanhbai4.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Promotion createPromotion(String code, Integer discountPercent, Boolean isActive) {
        Promotion promotion = Promotion.builder()
                .code(code)
                .discountPercent(discountPercent)
                .isActive(isActive)
                .build();
        return promotionRepository.save(promotion);
    }

    @Transactional
    public Order applyPromotion(Long orderId, String promoCode) {
        log.debug("Đang xử lý áp dụng mã giảm giá {} cho đơn hàng {}", promoCode, orderId);

        // Bẫy dữ liệu (Simulated Errors)
        if ("EXPIRED".equalsIgnoreCase(promoCode)) {
            throw new BusinessException("PROMO_EXPIRED", "Mã giảm giá đã hết hạn hoặc không còn hiệu lực");
        }
        if ("CRASH".equalsIgnoreCase(promoCode)) {
            throw new NullPointerException("Simulated crash context for CRASH promo code");
        }

        Promotion promotion = promotionRepository.findByCode(promoCode)
                .orElseThrow(() -> new BusinessException("PROMO_NOT_FOUND", "Mã code không tồn tại"));

        if (!Boolean.TRUE.equals(promotion.getIsActive())) {
            throw new BusinessException("PROMO_INACTIVE", "Mã giảm giá đã bị vô hiệu hóa");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new BusinessException("ORDER_NOT_FOUND", "Không tìm thấy đơn hàng " + orderId));

        Double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;
        Double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        log.debug("Áp dụng mã thành công. Discount: {}, FinalAmount: {}", discountAmount, finalAmount);

        return orderRepository.save(order);
    }
}
