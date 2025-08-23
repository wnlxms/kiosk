package com.wnlxms.kiosk.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wnlxms.kiosk.aop.AccessLoggAble;
import com.wnlxms.kiosk.aop.BlockBot;
import com.wnlxms.kiosk.service.CustomerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
public class CustomerController {
	private final CustomerService customerService;
	
	@BlockBot
	@AccessLoggAble(action = "포인트 조회/생성")
	@GetMapping("/{phoneNumber}/point")
	public int getPoint(@PathVariable String phoneNumber) {
		return customerService.getPointOrCreate(phoneNumber);
	}
}
