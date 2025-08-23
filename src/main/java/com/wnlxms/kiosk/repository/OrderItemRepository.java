package com.wnlxms.kiosk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wnlxms.kiosk.domain.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
    List<OrderItem> findAllByPayment_IdOrderById(Integer paymentId);

}
