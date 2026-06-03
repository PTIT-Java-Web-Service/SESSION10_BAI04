package com.rikkei.bai4.service;

import com.rikkei.bai4.dto.ApplyPromoRequest;
import com.rikkei.bai4.dto.PromoRequest;
import com.rikkei.bai4.entity.Order;
import com.rikkei.bai4.entity.Promotion;
import com.rikkei.bai4.exception.BusinessException;
import com.rikkei.bai4.repository.OrderRepository;
import com.rikkei.bai4.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PromoService {

    private final PromotionRepository promoRepository;
    private final OrderRepository orderRepository;

    public Promotion createPromo(PromoRequest req) {
        Promotion p = new Promotion();
        p.setCode(req.getCode());
        p.setDiscountPercent(req.getDiscountPercent());
        p.setIsActive(req.getIsActive());
        return promoRepository.save(p);
    }

    public Order applyPromo(ApplyPromoRequest req) {
        if ("EXPIRED".equals(req.getPromoCode())) {
            throw new BusinessException("Mã giảm giá đã hết hạn");
        }
        if ("CRASH".equals(req.getPromoCode())) {
            throw new NullPointerException("Simulated Crash");
        }

        Promotion promo = promoRepository.findByCode(req.getPromoCode())
                .orElseThrow(() -> new BusinessException("Mã code không tồn tại"));

        if (!promo.getIsActive()) {
            throw new BusinessException("Mã hết hạn/bị vô hiệu hóa");
        }

        Order order = orderRepository.findById(req.getOrderId())
                .orElseThrow(() -> new BusinessException("Đơn hàng không tồn tại"));

        double discountAmount = order.getTotalAmount() * promo.getDiscountPercent() / 100.0;
        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        return orderRepository.save(order);
    }
}
