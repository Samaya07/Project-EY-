package com.sam.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateRefundRequest {
	
	@NotNull(message="The reservation ID cannot be null")
	private Long reservationId;
	
	@Positive(message="The amount cannot be negative or zero")
	private Double amount;
	
	private String refundSource;
	private String refundId;
	
	public Long getReservationId() {
		return reservationId;
	}
	public void setReservationId(Long reservationId) {
		this.reservationId = reservationId;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getRefundSource() {
		return refundSource;
	}
	public void setRefundSource(String refundSource) {
		this.refundSource = refundSource;
	}
	public String getRefundId() {
		return refundId;
	}
	public void setRefundId(String refundId) {
		this.refundId = refundId;
	}
	
	

}
