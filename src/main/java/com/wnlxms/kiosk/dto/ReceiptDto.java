package com.wnlxms.kiosk.dto;

import com.wnlxms.kiosk.domain.Customer;
import com.wnlxms.kiosk.domain.Payment;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReceiptDto {
	private int paymentId;
	private String phoneNumber;
	private String formattedDateTime;
	private String totalAmount;
	private String pointEarn;
	private String paidAmount;
	private String takeout;

	public static ReceiptDto from(Payment entity) {
	    return ReceiptDto.builder()
	            .paymentId(entity.getId())
	            .phoneNumber(maskPhoneNumber(entity.getCustomer()))
	            .formattedDateTime(AppUtils.formatDateTime(entity.getTime()))
	            .totalAmount(AppUtils.formatPrice(entity.getTotalAmount()))
	            .pointEarn(AppUtils.formatPrice(entity.getPointEarn()))
	            .paidAmount(AppUtils.formatPrice(entity.getPaidAmount()))
	            .takeout(entity.getTakeout())
	            .build();
	}
	
	private static String maskPhoneNumber(Customer customer) {
		return customer == null ? "비회원" : customer.getPhoneNumber().substring(0, 3) + "-****-" + customer.getPhoneNumber().substring(9);
	}
}
