package com.wnlxms.kiosk.dto;

import com.wnlxms.kiosk.domain.AccessLog;
import com.wnlxms.kiosk.util.AppUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccessLogDto {
	private int id;
	private String time;
	private String ip;
	private String device;
	private String browser;
	private Integer isNew;
	private String action;
	
	public static AccessLogDto fromMasked(AccessLog entity) {
	    return AccessLogDto.builder()
	            .id(entity.getId())
	            .time(AppUtils.formatDateTime(entity.getTime()))
	            .ip(AppUtils.maskIp(entity.getIp()))
	            .device(entity.getDevice())
	            .browser(entity.getBrowser())
	            .isNew(entity.getIsNew())
	            .action(entity.getAction())
	            .build();
	}
	
	public static AccessLogDto from(AccessLog entity) {
	    return AccessLogDto.builder()
	            .id(entity.getId())
	            .time(AppUtils.formatDateTime(entity.getTime()))
	            .ip(entity.getIp())
	            .device(entity.getDevice())
	            .browser(entity.getBrowser())
	            .isNew(entity.getIsNew())
	            .action(entity.getAction())
	            .build();
	}
}
