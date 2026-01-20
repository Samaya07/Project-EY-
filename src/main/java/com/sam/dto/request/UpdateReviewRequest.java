package com.sam.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class UpdateReviewRequest {
	
	@NotNull(message="The Review ID cannot be null")
	private Long id;
	
	private Long tourId;
	
	@Min(value=1, message="The minimum rating possible is 1")
	@Max(value=10, message="The maximum rating possible is 10")
	private Integer rating;
	
	private String comment;

	
	public UpdateReviewRequest(@NotNull(message = "The Review ID cannot be null") Long id, Long tourId,
			@Min(value = 1, message = "The minimum rating possible is 1") @Max(value = 10, message = "The maximum rating possible is 10") Integer rating) {
		super();
		this.id = id;
		this.tourId = tourId;
		this.rating = rating;
	}
	

	public UpdateReviewRequest() {
		super();
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
