package com.sam.service;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;

import com.sam.dto.request.CreateReservationRequest;
import com.sam.dto.request.UpdateReservationRequest;
import com.sam.enums.Status;
import com.sam.exception.ReservationNotFoundException;
import com.sam.exception.TourNotFoundException;

import jakarta.validation.Valid;

public interface ReservationService {

	ResponseEntity<?> addReservation(CreateReservationRequest request) throws TourNotFoundException;

	ResponseEntity<?> getAll();

	ResponseEntity<?> getById(Long id) throws ReservationNotFoundException;

	ResponseEntity<?> updateReservation(@Valid UpdateReservationRequest request) throws ReservationNotFoundException;

	ResponseEntity<?> cancelReservation(Long id) throws ReservationNotFoundException;

	ResponseEntity<?> getByStatus(Status status);

	ResponseEntity<?> getByReserveDateGreaterThan(LocalDate date);
	
	ResponseEntity<?> getByReserveDateLessThan(LocalDate date);

}
