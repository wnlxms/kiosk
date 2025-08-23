package com.wnlxms.kiosk.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItemDto {
	private int productId;
	private int price;
	private int count;
	private String hotIce;
	private String size;
	private String cream;
	private String iceAmount;
}
