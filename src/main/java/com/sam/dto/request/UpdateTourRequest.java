package com.sam.dto.request;

import java.time.LocalDate;

import com.sam.enums.Status;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateTourRequest {
	
	@NotNull(message="The Tour Id cannot be empty")
	private Long id;
	
	private String title;
	private String description;
	
	private String destination;
	
	@Positive(message="The price cannot be negative or zero")
	private Double pricePerPerson;
	
	private LocalDate startDate;
	private LocalDate endDate;
	
	@Positive(message="The durationDays cannot be negative or zero")
	private Integer durationDays;
	
	@Positive(message="The total slots cannot be negative or zero")
	private Integer totalSlots;
	
	@PositiveOrZero(message="The available slots cannot be negative")
	private Integer availableSlots;
	
	private Status status;
	
	public UpdateTourRequest() {
		
	}	
	
	public UpdateTourRequest(@NotNull(message = "The Tour Id cannot be empty") Long id,
			@Positive(message = "The price cannot be negative or zero") Double pricePerPerson) {
		super();
		this.id = id;
		this.pricePerPerson = pricePerPerson;
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public Double getPricePerPerson() {
		return pricePerPerson;
	}
	public void setPricePerPerson(Double pricePerPerson) {
		this.pricePerPerson = pricePerPerson;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Integer getDurationDays() {
		return durationDays;
	}
	public void setDurationDays(Integer durationDays) {
		this.durationDays = durationDays;
	}
	public Integer getTotalSlots() {
		return totalSlots;
	}
	public void setTotalSlots(Integer totalSlots) {
		this.totalSlots = totalSlots;
	}
	public Integer getAvailableSlots() {
		return availableSlots;
	}
	public void setAvailableSlots(Integer availableSlots) {
		this.availableSlots = availableSlots;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	
	

}
