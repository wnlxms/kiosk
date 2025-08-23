package com.wnlxms.kiosk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wnlxms.kiosk.domain.AccessLog;

public interface AccessLogRepository extends JpaRepository<AccessLog, Integer> {
	List<AccessLog> findAllByOrderByIdDesc();
}