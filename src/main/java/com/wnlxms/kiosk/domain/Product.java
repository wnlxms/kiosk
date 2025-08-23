package com.wnlxms.kiosk.domain;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PRODUCTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
	@Id
	@Column(name = "ID")
	private int id;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "FILENAME")
	private String filename;
	
	@Column(name = "HOT_ICE")
	private int hotIce;
	
	@Column(name = "SIZE_CHANGE")
	private int sizeChange;
	
	@Column(name = "CREAM")
	private int cream;
	
	@Column(name = "ICE_AMOUNT")
	private int iceAmount;
	
	@Column(name = "SPECIAL")
	private int special;

	@Column(name = "PRICE")
	private int price;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "CATEGORY_ID")
	private Category category;
}
