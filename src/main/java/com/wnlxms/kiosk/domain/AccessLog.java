package com.wnlxms.kiosk.domain;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.wnlxms.kiosk.dto.ClientInfo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ACCESSLOGS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccessLog {
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "accesslog_seq_gen")
	@SequenceGenerator(name="accesslog_seq_gen", sequenceName="SEQ_accesslog", allocationSize=1)
	private int id;
	
	@Column(name = "TIME")
	private LocalDateTime time;
	
	@Column(name = "IP")
	private String ip;
	
	@Column(name = "DEVICE")
	private String device;
	
	@Column(name = "BROWSER")
	private String browser;
	
	@Column(name = "IS_NEW")
	private Integer isNew;
	
	@Column(name = "ACTION")
	private String action;
	
	public static AccessLog from(ClientInfo clientInfo, String action) {
		return AccessLog.builder()
				.time(LocalDateTime.now())
	            .ip(clientInfo.getIp())
	            .device(clientInfo.getDevice())
	            .browser(clientInfo.getBrowser())
	            .action(action)
	            .build();
	}
}
