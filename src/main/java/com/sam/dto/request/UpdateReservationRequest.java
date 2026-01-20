package com.sam.dto.request;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateReservationRequest {
	
	@NotNull(message="The Reservation Id cannot be empty")
	private Long id;
		
	@Positive(message="The number of people cannot be negative or zero")
	private Integer numberOfPersons;
	
	
	
	public UpdateReservationRequest(@NotNull(message = "The Reservation Id cannot be empty") Long id,
			@Positive(message = "The number of people cannot be negative or zero") Integer numberOfPersons) {
		super();
		this.id = id;
		this.numberOfPersons = numberOfPersons;
	}
	
	public UpdateReservationRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getNumberOfPersons() {
		return numberOfPersons;
	}
	public void setNumberOfPersons(Integer numberOfPersons) {
		this.numberOfPersons = numberOfPersons;
	}	
	

}
