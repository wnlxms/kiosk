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
public class ProductDetailDto {
	private String filename;
	private String name;
	private int price;
	private int hotIce;
	private int sizeChange;
	private int iceAmount;
	private int cream;
	
	public static ProductDetailDto from(Product entity) {
		return ProductDetailDto.builder()
				.filename(entity.getFilename())
				.name(entity.getName())
				.price(entity.getPrice())
				.hotIce(entity.getHotIce())
				.sizeChange(entity.getSizeChange())
				.iceAmount(entity.getIceAmount())
				.cream(entity.getCream())
				.build();
	}
}

