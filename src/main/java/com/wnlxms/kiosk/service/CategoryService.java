package com.wnlxms.kiosk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wnlxms.kiosk.dto.CategoryDto;
import com.wnlxms.kiosk.repository.CategoryRepository;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
	private final CategoryRepository categoryRepository;
	
	public List<CategoryDto> getAllCategoryList(){
		return AppUtils.mapToList(categoryRepository.findAllByOrderById(), CategoryDto::from);
	}
}
