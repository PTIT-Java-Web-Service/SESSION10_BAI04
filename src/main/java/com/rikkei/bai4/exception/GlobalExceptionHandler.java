package com.rikkei.bai4.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessException(BusinessException e) {
        log.warn("Cảnh báo (WARN) - HTTP 400: {}", e.getMessage());
        Map<String, Object> body = new HashMap<>();
        body.put("status", 400);
        body.put("errorCode", "PROMO_INVALID");
        body.put("message", e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException e) {
        log.warn("Cảnh báo (WARN) - HTTP 400: Validation failed");
        Map<String, Object> body = new HashMap<>();
        body.put("status", 400);
        body.put("errorCode", "PROMO_INVALID");
        body.put("message", "Dữ liệu truyền vào vi phạm Validation");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception e) {
        log.error("Lỗi hệ thống (ERROR) - HTTP 500: Lỗi không xác định", e);
        Map<String, Object> body = new HashMap<>();
        body.put("status", 500);
        body.put("message", "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
