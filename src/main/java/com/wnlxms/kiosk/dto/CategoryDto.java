package com.wnlxms.kiosk.dto;

import com.wnlxms.kiosk.domain.Category;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDto {
	private int id;
	private String name;

	public static CategoryDto from(Category entity) {
		return CategoryDto.builder()
				.id(entity.getId())
				.name(entity.getName())
				.build();
	}
}
