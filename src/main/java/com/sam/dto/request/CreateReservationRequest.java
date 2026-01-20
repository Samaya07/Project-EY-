package com.sam.dto.request;


import jakarta.validation.constraints.NotNull;

public class CreateReservationRequest {
	
	@NotNull(message="The tour Id cannot be null")
	private Long tourId;
	
	@NotNull(message="Please enter the number of people for the reservation")
	private Integer numberOfPersons;
	
	
	public CreateReservationRequest(@NotNull(message = "The tour Id cannot be null") Long tourId,
			@NotNull(message = "Please enter the number of people for the reservation") Integer numberOfPersons) {
		super();
		this.tourId = tourId;
		this.numberOfPersons = numberOfPersons;
	}
	
	public CreateReservationRequest() {
		super();
	}

	public Long getTourId() {
		return tourId;
	}
	public void setTourId(Long tourId) {
		this.tourId = tourId;
	}
	public Integer getNumberOfPersons() {
		return numberOfPersons;
	}
	public void setNumberOfPersons(Integer numberOfPersons) {
		this.numberOfPersons = numberOfPersons;
	}
	

}
