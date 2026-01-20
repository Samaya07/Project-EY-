package com.sam.service;

import org.springframework.http.ResponseEntity;

import com.sam.dto.request.CreateReviewRequest;
import com.sam.dto.request.UpdateReviewRequest;
import com.sam.exception.ReviewNotFoundException;
import com.sam.exception.TourNotFoundException;

import jakarta.validation.Valid;

public interface ReviewService {

	ResponseEntity<?> addReview(@Valid CreateReviewRequest request) throws TourNotFoundException;

	ResponseEntity<?> getAll();

	ResponseEntity<?> getAllByTour(Long id);

	ResponseEntity<?> updateReview(@Valid UpdateReviewRequest request) throws ReviewNotFoundException;

	ResponseEntity<?> deleteReview(Long id) throws ReviewNotFoundException;

}
