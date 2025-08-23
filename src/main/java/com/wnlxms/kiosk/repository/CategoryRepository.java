package com.wnlxms.kiosk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wnlxms.kiosk.domain.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
	List<Category> findAllByOrderById();
}
