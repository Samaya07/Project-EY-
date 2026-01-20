package com.sam.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sam.dto.request.CreateReservationRequest;
import com.sam.dto.request.UpdateReservationRequest;
import com.sam.enums.Status;
import com.sam.exception.ReservationNotFoundException;
import com.sam.exception.TourNotFoundException;
import com.sam.service.ReservationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user/reservations")
public class ReservationController {
	
	@Autowired
	private ReservationService reservationService;
	
	@PostMapping
	public ResponseEntity<?> addReservation(@Valid @RequestBody CreateReservationRequest request) throws TourNotFoundException
	{
		return reservationService.addReservation(request);
	}
	
	@GetMapping
	public ResponseEntity<?> getAll()
	{
		return reservationService.getAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) throws ReservationNotFoundException
	{
		return reservationService.getById(id);
	}
	
	@GetMapping("/getByStatus/{status}")
	public ResponseEntity<?> getByStatus(@PathVariable Status status)
	{
		return reservationService.getByStatus(status);
	}
	
	@GetMapping("/getByDateGreater/{date}")
	public ResponseEntity<?> getByReserveDateGreater(@PathVariable LocalDate date)
	{
		return reservationService.getByReserveDateGreaterThan(date);
	}
	
	@GetMapping("/getByDateLess/{date}")
	public ResponseEntity<?> getByReserveDateLessThan(@PathVariable LocalDate date)
	{
		return reservationService.getByReserveDateLessThan(date);
	}
	
	
	@PutMapping("/update")
	public ResponseEntity<?> updateReservation(@Valid @RequestBody UpdateReservationRequest request) throws ReservationNotFoundException
	{
		return reservationService.updateReservation(request);
	}
	
	@PutMapping("/cancel/{id}")
	public ResponseEntity<?> cancelReservation(@PathVariable Long id) throws ReservationNotFoundException
	{
		return reservationService.cancelReservation(id);
	}

}
