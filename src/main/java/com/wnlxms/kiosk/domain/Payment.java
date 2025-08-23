package com.wnlxms.kiosk.domain;

import java.time.LocalDateTime;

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

import com.wnlxms.kiosk.util.AppUtils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PAYMENTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_seq_gen")
	@SequenceGenerator(name="payment_seq_gen", sequenceName="SEQ_PAYMENT", allocationSize=1)
	@Column(name = "ID")
	private int id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "PHONENUMBER")
	private Customer customer;

	@Column(name = "TOTAL_AMOUNT")
	private int totalAmount;

	@Column(name = "POINT_USED")
	private Integer pointUsed;

	@Column(name = "PAID_AMOUNT")
	private Integer paidAmount;

	@Column(name = "TIME")
	private LocalDateTime time;

	@Column(name = "METHOD")
	private String method;

	@Column(name = "POINTEARN")
	private int pointEarn;

	@Column(name = "TAKEOUT")
	private String takeout;

	@Column(name = "STATUS")
	private String status;
	
	public static Payment create(Customer customer, int totalAmount, String method, String takeout) {
        Payment payment = new Payment();
        payment.setCustomer(customer);
        payment.setTotalAmount(totalAmount);
        payment.setTime(LocalDateTime.now());
        payment.setMethod(method);
        payment.setStatus("결제대기중");
        payment.setTakeout(takeout);
        return payment;
	}
	
	public Payment complete(int paidAmount, int pointUsed, String phoneNumber, boolean valid) {
		this.paidAmount = paidAmount;
		this.pointUsed = pointUsed;
		this.pointEarn = AppUtils.isBlank(phoneNumber) ? 0 : AppUtils.calculateEarn(this.totalAmount, pointUsed);
		this.status = valid ? "결제완료" : "비정상거래";
		return this;
	}
}
