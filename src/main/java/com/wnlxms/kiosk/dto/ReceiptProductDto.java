package com.wnlxms.kiosk.dto;

import com.wnlxms.kiosk.domain.OrderItem;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReceiptProductDto {
	private String name;
	private String price;
	private int count;
	private String option;
	private String totalPrice;

public static ReceiptProductDto from (OrderItem entity) {
    return ReceiptProductDto.builder()
            .name(entity.getProduct().getName())
            .price(AppUtils.formatPrice(entity.getProduct().getPrice()))
            .count(entity.getCount())
            .option(AppUtils.buildOptionText(entity))
            .totalPrice(calculateTotalPrice(entity))
            .build();
	}

	private static String calculateTotalPrice(OrderItem entity) {// 상품총가격 계산
		return AppUtils.formatPrice(
				entity.getOptionSize() == null || entity.getOptionSize().equals("Regular")
				? entity.getProduct().getPrice() * entity.getCount()
				: (entity.getProduct().getPrice() + 1200) * entity.getCount());
	}
}
