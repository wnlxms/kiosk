package com.wnlxms.kiosk.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wnlxms.kiosk.aop.AccessLoggAble;
import com.wnlxms.kiosk.aop.BlockBot;
import com.wnlxms.kiosk.dto.ProductByCategoryDto;
import com.wnlxms.kiosk.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories")
public class CategoryController {

	private final ProductService productService;

	@BlockBot
	@AccessLoggAble(action = "카테고리 상품 조회")
	@GetMapping("/{id}/products")
	public List<ProductByCategoryDto> getProductByCategory(@PathVariable int id) {
		return productService.getProductsByCategory(id);
	}
	
}
