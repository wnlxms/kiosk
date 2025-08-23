package com.wnlxms.kiosk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.wnlxms.kiosk.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	List<Product> findByCategory_IdOrderById(int categoryId); // 카테고리로 상품조회

	@Query("select p from Product p where p.special = 2 or p.id in (3,51,70) order by p.id") // 추천상품 조회
	List<Product> findRecommendedProducts();

	List<Product> findByIdIn(List<Integer> ids); // ID리스트받아서 상품가격조회
}
