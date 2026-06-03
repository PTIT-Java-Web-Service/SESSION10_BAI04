package com.rikkei.bai4.dto;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;
@Data
public class PromoRequest {
    private String code;
    @Min(1)
    @Max(100)
    private Integer discountPercent;
    private Boolean isActive;
}
