package com.sam.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sam.dto.request.CreateTourRequest;
import com.sam.dto.request.UpdateTourRequest;
import com.sam.enums.Status;
import com.sam.exception.TourNotFoundException;
import com.sam.service.TourService;

import jakarta.validation.Valid;

@RestController
public class TourController {

	@Autowired
	private TourService tourService;
	
	@PostMapping("/admin/addTour")
	public ResponseEntity<?> addTour(@Valid @RequestBody CreateTourRequest request)
	{
		return tourService.addTour(request);
	}
	
	@GetMapping("/user/tour")
	public ResponseEntity<?> getAll()
	{
		return tourService.getAll();
	}
	@GetMapping("/admin/tour")
	public ResponseEntity<?> getAllAdmin()
	{
		return tourService.getAllAdmin();
	}
	
	
	@GetMapping("/user/tour/id/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) throws TourNotFoundException
	{
		return tourService.getById(id);
	}
	
	@GetMapping("/user/tour/getBySlots/{id}")
	public ResponseEntity<?> getBySlots(@PathVariable Long id)
	{
		return tourService.getBySlots(id);
	}
	
	@GetMapping("/user/tour/getByDestination/{destination}")
	public ResponseEntity<?> getByDestination(@PathVariable String destination)
	{
		return tourService.getByDestination(destination);
	}
	
	@GetMapping("/user/tour/getByStartDate/{startDate}")
	public ResponseEntity<?> getByStartDate(@PathVariable LocalDate startDate)
	{
		return tourService.getByStartDate(startDate);
	}
	
	@GetMapping("/user/tour/getByPrice/{price}")
	public ResponseEntity<?> getByPrice(@PathVariable Double price)
	{
		return tourService.getByPrice(price);
	}
	
	@GetMapping("/user/tour/getByDuration/{duration}")
	public ResponseEntity<?> getByDuration(@PathVariable Integer duration)
	{
		return tourService.getByDuration(duration);
	}
	
	@GetMapping("/admin/tour/getByStatus/{status}")
	public ResponseEntity<?> getByStatus(@PathVariable Status status)
	{
		return tourService.getByStatus(status);
	}
	
	@PutMapping("/admin/tour/updateTour")
	public ResponseEntity<?> updateTour(@Valid @RequestBody UpdateTourRequest request) throws TourNotFoundException
	{
		return tourService.updateTour(request);
	}
	
	@PutMapping("/admin/tour/delete/{id}")
	public ResponseEntity<?> deleteTour(@PathVariable Long id) throws TourNotFoundException
	{
		return tourService.deleteTour(id);
	}
}
