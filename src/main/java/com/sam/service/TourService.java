package com.sam.service;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;

import com.sam.dto.request.CreateTourRequest;
import com.sam.dto.request.UpdateTourRequest;
import com.sam.enums.Status;
import com.sam.exception.TourNotFoundException;

import jakarta.validation.Valid;

public interface TourService {

	ResponseEntity<?> addTour(CreateTourRequest request);

	ResponseEntity<?> getAll();

	ResponseEntity<?> getById(Long id) throws TourNotFoundException;
	
	ResponseEntity<?> getBySlots(Long id);

	ResponseEntity<?> getByDestination(String destination);

	ResponseEntity<?> getByStartDate(LocalDate startDate);

	ResponseEntity<?> getByPrice(Double price);

	ResponseEntity<?> getByDuration(Integer duration);

	ResponseEntity<?> getByStatus(Status status);

	ResponseEntity<?> updateTour(@Valid UpdateTourRequest request) throws TourNotFoundException;

	ResponseEntity<?> deleteTour(Long id) throws TourNotFoundException;

	ResponseEntity<?> getAllAdmin();

}
