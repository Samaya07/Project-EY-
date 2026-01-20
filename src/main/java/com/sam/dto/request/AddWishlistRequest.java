package com.sam.dto.request;

import jakarta.validation.constraints.NotNull;

public class AddWishlistRequest {
		
	@NotNull(message="The tour ID cannot be null")
	private Long tourId;

	public AddWishlistRequest() {
		
	}
	
	
	public AddWishlistRequest(@NotNull(message = "The tour ID cannot be null") Long tourId) {
		super();
		this.tourId = tourId;
	}
	public Long getTourId() {
		return tourId;
	}
	public void setTourId(Long tourId) {
		this.tourId = tourId;
	}	
	

}
