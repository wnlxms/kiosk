package com.wnlxms.kiosk.dto;

import com.wnlxms.kiosk.domain.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductIdPriceDto {
	private int id;
	private int price;
	
	public static ProductIdPriceDto from(Product entity) {
		return ProductIdPriceDto.builder()
				.id(entity.getId())
				.price(entity.getPrice())
				.build();
	}
}
