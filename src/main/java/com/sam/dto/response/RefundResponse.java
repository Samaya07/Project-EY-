package com.sam.dto.response;

import java.time.LocalDate;

import com.sam.model.Status;

public class RefundResponse {
	
	private Long id;
	private Long reservationId;
	private Double amount;
	private LocalDate refundDate;
	private String refundSource;
	private String refundId;
	private Status status;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	public String getRefundId() {
		return refundId;
	}
	public void setRefundId(String refundId) {
		this.refundId = refundId;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	
	

}
