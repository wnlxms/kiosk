package com.wnlxms.kiosk.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wnlxms.kiosk.dto.ReceiptDto;
import com.wnlxms.kiosk.dto.ReceiptProductDto;
import com.wnlxms.kiosk.repository.OrderItemRepository;
import com.wnlxms.kiosk.repository.PaymentRepository;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReceiptService {
	private final PaymentRepository paymentRepository;
	private final OrderItemRepository orderItemRepository;

	@Transactional
	public ReceiptDto getReceipt(Integer paymentId) {
		return paymentRepository.findById(paymentId).map(ReceiptDto::from).orElseThrow(() -> new IllegalArgumentException("존재하지 않는 paymentId : " + paymentId));
	}

	@Transactional
	public List<ReceiptProductDto> getReceiptProductList(int paymentId) {
		return AppUtils.mapToList(orderItemRepository.findAllByPayment_IdOrderById(paymentId), ReceiptProductDto::from);
	}

}
