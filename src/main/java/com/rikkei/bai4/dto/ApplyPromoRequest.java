package com.rikkei.bai4.dto;
import lombok.Data;
@Data
public class ApplyPromoRequest {
    private Long orderId;
    private String promoCode;
}
