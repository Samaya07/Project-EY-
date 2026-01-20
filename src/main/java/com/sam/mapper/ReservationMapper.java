package com.sam.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.sam.dto.request.CreateReservationRequest;
import com.sam.dto.request.UpdateReservationRequest;
import com.sam.dto.response.ReservationResponse;
import com.sam.enums.Status;
import com.sam.model.Reservation;
import com.sam.model.Tour;
import com.sam.model.User;

@Component
public class ReservationMapper {
	
	
	public Reservation createRequestToReservation(CreateReservationRequest request, User user, Tour tour)
	{
		Reservation res = new Reservation();
				
		res.setUser(user);
		res.setTour(tour);
		res.setNumberOfPersons(request.getNumberOfPersons());
		res.setReservationDate(LocalDate.now());
		res.setTotalPrice(request.getNumberOfPersons()*tour.getPricePerPerson());
		res.setStatus(Status.CONFIRMED);
		
		return res;
	}
	
	public Reservation updateRequestToReservation(UpdateReservationRequest request, Reservation res)
	{
		res.setNumberOfPersons(request.getNumberOfPersons());
		res.setUpdatedAt(LocalDate.now());
		
		return res;
	}
	
	public ReservationResponse toResponse(Reservation res)
	{
		ReservationResponse response = new ReservationResponse();
		
		response.setId(res.getId());
		response.setNumberOfPersons(res.getNumberOfPersons());
		response.setReservationDate(res.getReservationDate());
		response.setStatus(res.getStatus());
		response.setUserId(res.getUser().getId());
		response.setTourId(res.getTour().getId());
		response.setTotalPrice(res.getTotalPrice());
		
		return response;
	}

	
}
