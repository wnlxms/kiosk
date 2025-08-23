package com.wnlxms.kiosk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wnlxms.kiosk.dto.ProductByCategoryDto;
import com.wnlxms.kiosk.dto.ProductDetailDto;
import com.wnlxms.kiosk.repository.ProductRepository;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository productRepository;

	public List<ProductByCategoryDto> getProductsByCategory(int categoryId) {
		if (categoryId == 0) {
			return AppUtils.mapToList(productRepository.findRecommendedProducts(), ProductByCategoryDto::from);

		}
		return AppUtils.mapToList(productRepository.findByCategory_IdOrderById(categoryId), ProductByCategoryDto::from);
	}

	public ProductDetailDto getProductDetail(int productId) {
		return ProductDetailDto.from(productRepository.findById(productId).get());
	}

}
