package com.wnlxms.kiosk.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wnlxms.kiosk.aop.AccessLoggAble;
import com.wnlxms.kiosk.aop.BlockBot;
import com.wnlxms.kiosk.dto.CartItemDto;
import com.wnlxms.kiosk.dto.PaymentCheckDto;
import com.wnlxms.kiosk.service.PaymentCheckService;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {
	private final PaymentCheckService paymentCheckService;

	@BlockBot
	@AccessLoggAble(action = "결제 유효성 체크")
	@PostMapping("/validate")
	public ResponseEntity<PaymentCheckDto> validatePayment(
			@RequestParam String cart, 
			@RequestParam String phoneNumber,
			@RequestParam int point, 
			@RequestParam String payType, 
			@RequestParam String takeout,
			@RequestParam int totalPrice) {
		List<CartItemDto> clientCartItems = AppUtils.parseJsontoList(cart, CartItemDto.class);
		return ResponseEntity.ok(paymentCheckService.getPaymentCheckAndCreate(clientCartItems, phoneNumber, point, payType, takeout, totalPrice));
	}
	
	@AccessLoggAble(action = "결제 실행")
	@PostMapping("/complete")
	public ResponseEntity<PaymentCheckDto> paymentComplete(
			@RequestParam String cart, 
			@RequestParam String phoneNumber,
			@RequestParam int point,
			@RequestParam int paymentId,
			@RequestParam int paidAmount,
			@RequestParam int pointUsed,
			@RequestParam int totalPrice
			) {
		List<CartItemDto> clientCartItems = AppUtils.parseJsontoList(cart, CartItemDto.class);
		return ResponseEntity.ok(paymentCheckService.completePayment(clientCartItems, phoneNumber, point, totalPrice, paymentId, paidAmount, pointUsed));
	}
	
	@AccessLoggAble(action = "모바일 결제 실행")
	@GetMapping("/mobilecomplete")
	public ResponseEntity<Void> paymentCompledte(
			@RequestParam String cart, 
			@RequestParam String phoneNumber,
			@RequestParam int point,
			@RequestParam int paymentId,
			@RequestParam int paidAmount,
			@RequestParam int pointUsed,
			@RequestParam int totalPrice
			) {
		List<CartItemDto> clientCartItems = AppUtils.parseJsontoList(cart, CartItemDto.class);
		paymentCheckService.completePayment(clientCartItems, phoneNumber, point, totalPrice, paymentId, paidAmount, pointUsed);
	    return ResponseEntity.status(302)
	            .header("Location", "/receipt/" + paymentId)
	            .build();
	}
}
