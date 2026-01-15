package com.sam.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateRefundRequest {
	
	@NotNull(message="The reservation ID cannot be null")
	private Long reservationId;
	
	@Positive(message="The amount cannot be negative or zero")
	private Double amount;
	
	private LocalDate refundDate;
	private String refundSource;
	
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
	public LocalDate getRefundDate() {
		return refundDate;
	}
	public void setRefundDate(LocalDate refundDate) {
		this.refundDate = refundDate;
	}
	public String getRefundSource() {
		return refundSource;
	}
	public void setRefundSource(String refundSource) {
		this.refundSource = refundSource;
	}
	
	

}
