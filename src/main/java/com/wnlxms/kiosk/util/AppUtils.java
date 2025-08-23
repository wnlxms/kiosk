package com.wnlxms.kiosk.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wnlxms.kiosk.domain.OrderItem;
import com.wnlxms.kiosk.dto.ClientInfo;

public class AppUtils {
	private AppUtils() {};
	
	private static final ObjectMapper mapper = new ObjectMapper();

	public static <T> List<T> parseJsontoList(String json, Class<T> clazz) { // JSON -> List 파싱
		try {
			return mapper.readValue(json, mapper.getTypeFactory().constructCollectionType(List.class, clazz));
		} catch (JsonProcessingException e) {
			throw new IllegalArgumentException("JSON 파싱 실패", e);
		}
	}

	public static <T, R> List<R> mapToList(List<T> list, Function<T, R> mapper) { // 리스트 요소 매핑
		return list.stream().map(mapper).collect(Collectors.toList());
	}

	public static boolean isBlank(String str) { // String null 공백 체크
		return str == null || str.trim().isEmpty();
	}
	
	public static boolean isNotBlank(String str) {
	    return str != null && !str.trim().isEmpty();
	}

	public static int calculateEarn(int paidAmount, int pointUsed) { // 포인트 적립량 계산
		return (paidAmount - pointUsed) * 5 / 100;
	}

	public static String formatDateTime(LocalDateTime time) { // LocalDateTime ->  String 변환
		return time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
	}
	
	public static String formatPrice(int price) { //금액 포맷팅
	    return String.format("%,d", price);
	}
	
	public static String buildOptionText(OrderItem orderItem) {
		return Stream.of(
				orderItem.getOptionHotIce() == null ? "" : "└옵션 : " + orderItem.getOptionHotIce(),
				orderItem.getOptionSize(),
				orderItem.getOptionCream(),
				orderItem.getOptionIceAmount()
				)
				.filter(AppUtils::isNotBlank)
				.collect(Collectors.joining(", "));
	}
	
	public static ClientInfo getClientInfo(HttpServletRequest request) {
		String ip = request.getHeader("X-Forwarded-For");
		if (AppUtils.isBlank(ip) || "unknown".equalsIgnoreCase(ip)) ip = request.getRemoteAddr();
		
		String userAgent = request.getHeader("User-Agent");
		if (AppUtils.isBlank(userAgent)) return new ClientInfo(ip, "Unknown", "Unknown");
		userAgent = userAgent.toLowerCase();
	
		String browser = userAgent.contains("kakaotalk") ? "KakaoTalk"
		        : userAgent.contains("edg") ? "Edge"
		        : userAgent.contains("chrome") ? "Chrome"
		        : userAgent.contains("firefox") ? "Firefox"
		        : userAgent.contains("safari") ? "Safari"
		        : "Other";
		String device = userAgent.contains("android") || userAgent.contains("iphone") ? "mobile" : "pc";
	
		return new ClientInfo(ip, browser, device);
	}
	
    public static String maskIp(String ip) {
        String[] parts = ip.split("\\.");
        if (parts.length == 4) {
            return "(" + parts[0] + "." + parts[1] + ")";
        }
        return ip;
    }
}



