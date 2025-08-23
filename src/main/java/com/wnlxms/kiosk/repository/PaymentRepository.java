package com.wnlxms.kiosk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wnlxms.kiosk.domain.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
	
}
