package com.sam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sam.dto.request.CreateReviewRequest;
import com.sam.dto.request.UpdateReviewRequest;
import com.sam.exception.ReviewNotFoundException;
import com.sam.exception.TourNotFoundException;
import com.sam.service.ReviewService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user/reviews")
public class ReviewController {
	
	@Autowired
	private ReviewService reviewService;
	
	@PostMapping
	public ResponseEntity<?> addReview(@Valid @RequestBody CreateReviewRequest request) throws TourNotFoundException
	{
		return reviewService.addReview(request);
	}
	
	@GetMapping
	public ResponseEntity<?> getAll()
	{
		return reviewService.getAll();
	}
	
	@GetMapping("/tour/{id}")
	public ResponseEntity<?> getAllByTour(@PathVariable Long id)
	{
		return reviewService.getAllByTour(id);
	}
	
	@PutMapping("/update")
	public ResponseEntity<?> updateReview(@Valid @RequestBody UpdateReviewRequest request) throws ReviewNotFoundException
	{
		return reviewService.updateReview(request);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteReview(@PathVariable Long id) throws ReviewNotFoundException
	{
		return reviewService.deleteReview(id);
	}

}
