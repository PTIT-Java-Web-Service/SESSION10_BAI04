package com.rikkei.bai4.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private Integer discountPercent;
    private Boolean isActive;
}
