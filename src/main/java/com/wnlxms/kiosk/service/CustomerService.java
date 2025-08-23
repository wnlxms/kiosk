package com.wnlxms.kiosk.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.wnlxms.kiosk.domain.Customer;
import com.wnlxms.kiosk.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {
	private final CustomerRepository customerRepository;

	
	public Optional<Integer> findPoint(String phoneNumber) {
		return customerRepository.findByPhoneNumber(phoneNumber).map(Customer::getPoint);
	}
	public int getPointOrCreate(String phoneNumber) {//조회 없으면 생성
		return findPoint(phoneNumber)
				.orElseGet(() -> {
					customerRepository.save(new Customer(phoneNumber, 0));
					return 0;
				});
	}
	
	public int getPoint(String phoneNumber) {//조회
		return findPoint(phoneNumber)
				.orElse(0);
	}
}
