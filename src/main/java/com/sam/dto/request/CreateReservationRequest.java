package com.sam.dto.request;

import java.time.LocalDate;


import jakarta.validation.constraints.NotNull;

public class CreateReservationRequest {
	
	@NotNull(message="The tour ID cannot be null")
	private Long tourId;
	
	@NotNull(message="The user ID cannot be null")
	private Long userId;
	
	@NotNull(message="Please enter the number of people for the reservation")
	private Integer numberOfPersons;
	
	private LocalDate reservationDate;
	
	public Long getTourId() {
		return tourId;
	}
	public void setTourId(Long tourId) {
		this.tourId = tourId;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Integer getNumberOfPersons() {
		return numberOfPersons;
	}
	public void setNumberOfPersons(Integer numberOfPersons) {
		this.numberOfPersons = numberOfPersons;
	}
	public LocalDate getReservationDate() {
		return reservationDate;
	}
	public void setReservationDate(LocalDate reservationDate) {
		this.reservationDate = reservationDate;
	}
	

}
