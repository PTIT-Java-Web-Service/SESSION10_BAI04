package com.rikkei.bai4.repository;
import com.rikkei.bai4.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<Order, Long> {}
