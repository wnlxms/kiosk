package com.wnlxms.kiosk.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wnlxms.kiosk.domain.Customer;
import com.wnlxms.kiosk.domain.OrderItem;
import com.wnlxms.kiosk.domain.Payment;
import com.wnlxms.kiosk.dto.CartItemDto;
import com.wnlxms.kiosk.dto.PaymentCheckDto;
import com.wnlxms.kiosk.dto.ProductIdPriceDto;
import com.wnlxms.kiosk.dto.ValidationResult;
import com.wnlxms.kiosk.repository.CustomerRepository;
import com.wnlxms.kiosk.repository.OrderItemRepository;
import com.wnlxms.kiosk.repository.PaymentRepository;
import com.wnlxms.kiosk.repository.ProductRepository;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentCheckService {

	private final ProductRepository productRepository;
	private final CustomerRepository customerRepository;
	private final PaymentRepository paymentRepository;
	private final OrderItemRepository orderItemRepository;
	private final CustomerService customerService;
	
	/*클라값 체크 & 결제정보 미리생성*/
	@Transactional
	public PaymentCheckDto getPaymentCheckAndCreate(List<CartItemDto> clientCartItems , String phoneNumber, int clientPoint, String payType, String takeout, int clientTotalPrice) {
		ValidationResult result = validatePayment(clientCartItems, phoneNumber, clientPoint, clientTotalPrice);
		Payment payment = paymentRepository.save(Payment.create(customerRepository.getReferenceById(phoneNumber), result.getDbTotalPrice(), payType, takeout));
		int paymentId = payment.getId();
		List<OrderItem> orderItems = clientCartItems.stream()
				.map(dto -> OrderItem.from(dto, payment, productRepository.getReferenceById(dto.getProductId())))
				.collect(Collectors.toList());
		orderItemRepository.saveAll(orderItems);
		return new PaymentCheckDto(result.isValid(), paymentId, result.getMessage());
	}
	
	/*결제완료시 db 업데이트*/
	@Transactional
	public PaymentCheckDto completePayment(List<CartItemDto> clientCartItems , String phoneNumber, int clientPoint, int clientTotalPrice, int paymentId, int paidAmount, int pointUsed) {
		ValidationResult result = validatePayment(clientCartItems, phoneNumber, clientPoint, clientTotalPrice);
	    Payment payment = paymentRepository.getReferenceById(paymentId);
	    if(pointUsed < 0 || clientPoint < pointUsed) result.setValid(false);
	    payment.complete(paidAmount, pointUsed, phoneNumber,result.isValid());
	    if(result.isValid()) {
	    	if(!AppUtils.isBlank(phoneNumber)) {
	    		Customer customer = customerRepository.findById(phoneNumber).orElseThrow(() -> new IllegalArgumentException("고객없음 : " + phoneNumber));
	    		customer.updatePoint(payment.getPointEarn() - payment.getPointUsed());
	    	}
	    }
	    return new PaymentCheckDto(result.isValid(), paymentId, result.getMessage());
	}
	
	/*클라값 체크*/
	private ValidationResult validatePayment(List<CartItemDto> clientCartItems, String phoneNumber, int clientPoint, int clientTotalPrice) {
		List<Integer> ids = AppUtils.mapToList(clientCartItems, CartItemDto::getProductId);
		List<ProductIdPriceDto> dbIdPriceList = AppUtils.mapToList(productRepository.findByIdIn(ids), ProductIdPriceDto::from);
		Map<Integer, Integer> priceMap = dbIdPriceList.stream().collect(Collectors.toMap(ProductIdPriceDto::getId, ProductIdPriceDto::getPrice));
		int clientCartTotalPrice = clientCartItems.stream().mapToInt(CartItemDto::getPrice).sum();
		int dbTotalPrice = clientCartItems.stream()
				.mapToInt(dto -> (priceMap.get(dto.getProductId()) + ("L".equals(dto.getSize()) ? 1200 : 0)) * dto.getCount()).sum();
		
		Integer dbPoint = AppUtils.isBlank(phoneNumber) ? 0 : customerService.getPointOrCreate(phoneNumber);
		
		boolean priceMatch = clientCartTotalPrice == dbTotalPrice && clientTotalPrice == dbTotalPrice;
		boolean pointMatch = clientPoint == dbPoint;
		boolean valid = priceMatch && pointMatch;	
		
		String message = "";
		if (!valid) {
			message = priceMatch ? "" : "상품가격 정보 변조확인됨";
			message += message.equals("") ? "" : "<br>";
			message += pointMatch ? "" : "포인트 정보 변조확인됨";
		}
		return new ValidationResult(valid, message, dbTotalPrice);
	}
}
