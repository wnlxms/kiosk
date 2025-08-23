package com.wnlxms.kiosk.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderListDto {
	private int productId;
	private int count;
	private String option1;
	private String option2;
	private String option3;
	private String option4;
}
