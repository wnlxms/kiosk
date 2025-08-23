package com.wnlxms.kiosk.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wnlxms.kiosk.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {
	Optional<Customer> findByPhoneNumber(String PhoneNumber);
}
