package com.wnlxms.kiosk.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.wnlxms.kiosk.dto.CartItemDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ORDERITEMS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "orderlist_seq_gen")
	@SequenceGenerator(name="orderlist_seq_gen", sequenceName="SEQ_ORDERLIST", allocationSize=1)
	private int id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PAYMENT_ID")
	private Payment payment;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PRODUCT_ID")
	private Product product;

	@Column(name = "COUNT")
	private int count;

	@Column(name = "OPTION_HOTICE")
	private String optionHotIce;

	@Column(name = "OPTION_SIZE")
	private String optionSize;

	@Column(name = "OPTION_CREAM")
	private String optionCream;

	@Column(name = "OPTION_ICEAMOUNT")
	private String optionIceAmount;

	
	public static OrderItem from(CartItemDto cartItemDto, Payment payment, Product product) {
		OrderItem orderItem = new OrderItem();
		orderItem.setPayment(payment);
        orderItem.setProduct(product);
        orderItem.setCount(cartItemDto.getCount());
        orderItem.setOptionHotIce(cartItemDto.getHotIce());
        orderItem.setOptionSize("L".equals(cartItemDto.getSize()) ? "Large" :
                                "R".equals(cartItemDto.getSize()) ? "Regular" : "");
        orderItem.setOptionCream(cartItemDto.getCream());
        orderItem.setOptionIceAmount(cartItemDto.getIceAmount());
        return orderItem;
		
	}
}
