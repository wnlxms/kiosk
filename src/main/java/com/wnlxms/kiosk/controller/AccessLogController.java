package com.wnlxms.kiosk.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.wnlxms.kiosk.aop.BlockBot;
import com.wnlxms.kiosk.dto.AccessLogDto;
import com.wnlxms.kiosk.service.AccessLogService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/accesslogs")
public class AccessLogController {
	private final AccessLogService accessLogService;

	@BlockBot
	@ResponseBody
	@PostMapping("/read")
	public List<AccessLogDto> logsread() {
		accessLogService.logUpdate();
		return accessLogService.getAllLogs(true);
	}
	
	@BlockBot
	@ResponseBody
	@GetMapping("/full")
	public List<AccessLogDto> getFullLogs() {
		return accessLogService.getAllLogs(false);
	}

}
