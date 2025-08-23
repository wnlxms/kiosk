package com.wnlxms.kiosk.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CUSTOMERS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
	@Id
	@Column(name = "PHONENUMBER")
	private String phoneNumber;

	@Column(name = "POINT")
	private int point;
	
	public void updatePoint(int pointEarn) {
		this.point += pointEarn;
	}
}
