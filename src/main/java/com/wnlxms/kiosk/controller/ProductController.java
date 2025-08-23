package com.wnlxms.kiosk.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wnlxms.kiosk.aop.AccessLoggAble;
import com.wnlxms.kiosk.aop.BlockBot;
import com.wnlxms.kiosk.dto.ProductDetailDto;
import com.wnlxms.kiosk.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	@BlockBot
	@AccessLoggAble(action = "상품 모달 조회")
	@GetMapping("/{id}")
	public ProductDetailDto getProductDetail(@PathVariable int id) {
		return productService.getProductDetail(id);
	}
}
	
