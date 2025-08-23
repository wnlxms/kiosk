package com.wnlxms.kiosk.aop;

import javax.servlet.http.HttpServletRequest;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.wnlxms.kiosk.service.AccessLogService;

import lombok.RequiredArgsConstructor;

@Aspect
@Component
@RequiredArgsConstructor
@Order(2)
public class AccessLogAspect {
	private final AccessLogService accessLogService;
	
    @Around("@annotation(accessLoggable)")
    public Object logExecution(ProceedingJoinPoint joinPoint, AccessLoggAble accessLoggable) throws Throwable {
    	HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
    	accessLogService.addLog(accessLoggable.action(), request);
        return joinPoint.proceed();
    }
}
