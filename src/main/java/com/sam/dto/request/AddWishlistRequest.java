package com.sam.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class AddWishlistRequest {
	
	@NotNull(message="The user ID cannot be null")
	private Long userId;
	
	@NotNull(message="The tour ID cannot be null")
	private Long tourId;
	
	private LocalDate addedAt;
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getTourId() {
		return tourId;
	}
	public void setTourId(Long tourId) {
		this.tourId = tourId;
	}
	public LocalDate getAddedAt() {
		return addedAt;
	}
	public void setAddedAt(LocalDate addedAt) {
		this.addedAt = addedAt;
	}
	
	

}
