package com.wnlxms.kiosk.dto;

import com.wnlxms.kiosk.domain.Product;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductByCategoryDto {
	private int id;
	private String filename;
	private String name;
	private String price;
	private int special;
	
	public static ProductByCategoryDto from(Product entity) {
	    return ProductByCategoryDto.builder()
	            .id(entity.getId())
	            .filename(entity.getFilename())
	            .name(entity.getName())
	            .price(AppUtils.formatPrice(entity.getPrice()))
	            .special(entity.getSpecial())
	            .build();
	}
}
