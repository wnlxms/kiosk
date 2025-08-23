package com.wnlxms.kiosk.aop;


import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import com.wnlxms.kiosk.dto.ClientInfo;
import com.wnlxms.kiosk.util.AppUtils;


@Aspect
@Component
@Order(1)
public class BotBlockAspect {
    private static final Logger log = LoggerFactory.getLogger(BotBlockAspect.class);

	@Around("@annotation(BlockBot)")
	public Object blockBots(ProceedingJoinPoint joinPoint) throws Throwable {
		boolean botDetected = false;
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
		ClientInfo clientInfo = AppUtils.getClientInfo(request);

		String userAgent = AppUtils.isBlank(request.getHeader("User-Agent")) ? "" : request.getHeader("User-Agent").toLowerCase();

		String[] botKeywords = {"bot","spider","crawl","wget","curl","python"};
		botDetected = Arrays.stream(botKeywords).anyMatch(userAgent::contains);

		if (!botDetected && ("Other".equals(clientInfo.getBrowser())
		        || "Unknown".equals(clientInfo.getBrowser())
		        || "Unknown".equals(clientInfo.getDevice()))) {
		    botDetected = true;
		}

		if (!botDetected && (request.getHeader("Accept-Language") == null 
		        || request.getHeader("Accept-Encoding") == null)) {
		    botDetected = true;
		}

		if (botDetected) {
		    log.warn("봇 감지됨: ip={}, uri={}, ua={}",
		            request.getRemoteAddr(),
		            request.getRequestURI(),
		            userAgent);
		    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "봇 차단됨");
		}
		return joinPoint.proceed();

	}
}
