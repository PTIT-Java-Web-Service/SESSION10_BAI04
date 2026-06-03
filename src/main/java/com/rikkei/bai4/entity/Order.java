package com.rikkei.bai4.entity;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double totalAmount;
    private Double discountAmount;
    private Double finalAmount;
}
