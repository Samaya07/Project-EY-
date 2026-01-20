package com.sam.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.sam.dto.request.CreateTourRequest;
import com.sam.dto.request.UpdateTourRequest;
import com.sam.dto.response.TourResponse;
import com.sam.model.Tour;

@Component
public class TourMapper {
	
	public Tour createRequestToTour(CreateTourRequest request)
	{
		Tour tour = new Tour();
		
		tour.setTitle(request.getTitle());
		tour.setDescription(request.getDescription());
		tour.setDestination(request.getDestination());
		tour.setPricePerPerson(request.getPricePerPerson());
		tour.setStartDate(request.getStartDate());
		tour.setEndDate(request.getEndDate());
		tour.setDurationDays(request.getDurationDays());
		tour.setTotalSlots(request.getTotalSlots());
		tour.setAvailableSlots(request.getAvailableSlots());
		tour.setStatus(request.getStatus());
		tour.setCreatedAt(LocalDate.now());
		
		return tour;
	}
	
	public Tour updateRequestToTour(UpdateTourRequest request, Tour tour)
	{
		if(request.getTitle() != null) tour.setTitle(request.getTitle());
		if(request.getDescription() != null) tour.setDescription(request.getDescription());
		if(request.getDestination() != null) tour.setDestination(request.getDestination());
		if(request.getPricePerPerson() != null) tour.setPricePerPerson(request.getPricePerPerson());
		if(request.getStartDate() != null) tour.setStartDate(request.getStartDate());
		if(request.getEndDate() != null) tour.setEndDate(request.getEndDate());
		if(request.getDurationDays() != null) tour.setDurationDays(request.getDurationDays());
		if(request.getTotalSlots() != null) tour.setTotalSlots(request.getTotalSlots());
		if(request.getAvailableSlots() != null) tour.setAvailableSlots(request.getAvailableSlots());
		if(request.getStatus() != null) tour.setStatus(request.getStatus());
		tour.setUpdatedAt(LocalDate.now());
		
		return tour;
	}

	public TourResponse toResponse(Tour tour)
	{
		TourResponse response = new TourResponse();
		
		response.setId(tour.getId());
		response.setTitle(tour.getTitle());
		response.setDescription(tour.getDescription());
		response.setDestination(tour.getDestination());
		response.setPricePerPerson(tour.getPricePerPerson());
		response.setStartDate(tour.getStartDate());
		response.setEndDate(tour.getEndDate());
		response.setDurationDays(tour.getDurationDays());
		response.setTotalSlots(tour.getTotalSlots());
		response.setAvailableSlots(tour.getAvailableSlots());
		response.setStatus(tour.getStatus());
		
		return response;
	}
}
