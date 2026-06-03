package com.rikkei.bai4.controller;

import com.rikkei.bai4.dto.ApplyPromoRequest;
import com.rikkei.bai4.dto.PromoRequest;
import com.rikkei.bai4.service.PromoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PromoController {

    private final PromoService promoService;

    @PostMapping("/promo")
    public ResponseEntity<?> createPromo(@Valid @RequestBody PromoRequest req) {
        return ResponseEntity.ok(promoService.createPromo(req));
    }

    @PostMapping("/promo/apply")
    public ResponseEntity<?> applyPromo(@RequestBody ApplyPromoRequest req) {
        return ResponseEntity.ok(promoService.applyPromo(req));
    }
}
