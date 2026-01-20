package com.sam.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreateReviewRequest {
		
	@NotNull(message="The tour ID cannot be null")
	private Long tourId;
	
	@Min(value=1, message="The minimum rating possible is 1")
	@Max(value=10, message="The maximum rating possible is 10")
	private Integer rating;
	
	private String comment;
	
	
	public CreateReviewRequest() {
		super();
	}
	public CreateReviewRequest(@NotNull(message = "The tour ID cannot be null") Long tourId,
			@Min(value = 1, message = "The minimum rating possible is 1") @Max(value = 10, message = "The maximum rating possible is 10") Integer rating,
			String comment) {
		super();
		this.tourId = tourId;
		this.rating = rating;
		this.comment = comment;
	}
	public Long getTourId() {
		return tourId;
	}
	public void setTourId(Long tourId) {
		this.tourId = tourId;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	

}
