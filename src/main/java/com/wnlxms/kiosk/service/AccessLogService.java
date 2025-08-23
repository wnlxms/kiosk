package com.wnlxms.kiosk.service;

import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Service;

import com.wnlxms.kiosk.domain.AccessLog;
import com.wnlxms.kiosk.dto.AccessLogDto;
import com.wnlxms.kiosk.repository.AccessLogRepository;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccessLogService {
	private final AccessLogRepository accessLogRepository;

	public List<AccessLogDto> getAllLogs(boolean masked) {
		return masked ? AppUtils.mapToList(accessLogRepository.findAllByOrderByIdDesc(), AccessLogDto::fromMasked)
				: AppUtils.mapToList(accessLogRepository.findAllByOrderByIdDesc(), AccessLogDto::from);
	}

	public void logUpdate() {
		List<AccessLog> logs = accessLogRepository.findAll().stream()
				.filter(log -> log.getIsNew() == null)
				.map(log -> { log.setIsNew(0); return log; })
				.collect(Collectors.toList());
		accessLogRepository.saveAll(logs);
	}

	public void addLog(String action, HttpServletRequest request) {
		accessLogRepository.save(AccessLog.from(AppUtils.getClientInfo(request), action));
	}
}
