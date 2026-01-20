package com.sam.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.request.CreateReviewRequest;
import com.sam.dto.request.UpdateReviewRequest;
import com.sam.dto.response.ReviewResponse;
import com.sam.enums.Status;
import com.sam.exception.ReviewNotFoundException;
import com.sam.exception.TourNotFoundException;
import com.sam.mapper.ReviewMapper;
import com.sam.model.Review;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.repository.ReviewRepository;
import com.sam.repository.TourRepository;

import jakarta.validation.Valid;

@Service
public class ReviewServiceImpl implements ReviewService {
	
	@Autowired
	private ReviewRepository reviewRepo;
	
	@Autowired
	private ReviewMapper reviewMapper;
	
	@Autowired
	private CurrentUserUtil currentUserUtil;
	
	@Autowired
	private TourRepository tourRepo;

	@Override
	public ResponseEntity<?> addReview(@Valid CreateReviewRequest request) throws TourNotFoundException {
		
		User authenticatedUser = currentUserUtil.getUser();
		Tour tour = tourRepo.findByIdAndStatus(request.getTourId(), Status.COMPLETED)
				.orElseThrow(() -> new TourNotFoundException("The tour with given Id doesn't exist or is not completed yet"));
				
		if(authenticatedUser == null)
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("The user is not authenticated");
		
		if(tour == null)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour Id:"+request.getTourId()+" has either been Cancelled or is not Completed yet.");
		
		boolean exists = authenticatedUser.getReservationHistory().stream()
		.anyMatch(res -> res.getTour().getId().equals(request.getTourId()));
		
		if(!exists)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour with id:"+request.getTourId()+" was not reserved by you, hence you cannot leave a review here.");
		
		Review review = reviewMapper.createRequestToReview(request, authenticatedUser, tour);
		Review savedReview = reviewRepo.save(review);
		
		ReviewResponse response = reviewMapper.toResponse(savedReview);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(response);
	}

	@Override
	public ResponseEntity<?> getAll() {
		
		User user = currentUserUtil.getUser();
		
		List<Review> reviews = reviewRepo.findAllByUserId(user.getId());
		
		if(reviews.isEmpty())
		{
			return ResponseEntity.ok("You have not written any reviews yet.");
		}
		
		List<ReviewResponse> responses = new ArrayList<>();
		
		for(Review review : reviews)
			responses.add(reviewMapper.toResponse(review));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getAllByTour(Long id) {
		
		List<Review> reviews = reviewRepo.findAllByTourId(id);
		
		if(reviews.isEmpty())
		{
			return ResponseEntity.ok("There are no reviews for this tour yet.");
		}
		
		List<ReviewResponse> responses = new ArrayList<>();
		
		for(Review review : reviews)
			responses.add(reviewMapper.toResponse(review));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> updateReview(@Valid UpdateReviewRequest request) throws ReviewNotFoundException {
		
		Review review = reviewRepo.findById(request.getId())
				.orElseThrow(() -> new ReviewNotFoundException("The review with given id doesnt exist"));
		if(review == null)
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("The review with id: "+request.getId()+"doesn't exist");
		
		Tour tour = tourRepo.findByIdAndStatus(review.getTour().getId(), Status.COMPLETED).orElse(null);
		
		if(review.getUser().getId() != currentUserUtil.getUser().getId())
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("You are not allowed to make this request since the review belongs to a different account");
				
		if(tour == null)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour Id:"+review.getTour().getId()+" belonging to the review either doesnt exist or has been cancelled");
		
		Review updatedReview = reviewMapper.updateRequestToReview(request, review, tour);
		Review savedReview = reviewRepo.save(updatedReview);
		ReviewResponse response = reviewMapper.toResponse(savedReview);
		
		return ResponseEntity.status(HttpStatus.OK)
				.body(response);
	}

	@Override
	public ResponseEntity<?> deleteReview(@PathVariable Long id) throws ReviewNotFoundException {
		
		Review review = reviewRepo.findById(id)
				.orElseThrow(() -> new ReviewNotFoundException("The review with given id doesnt exist"));
		if(review == null)
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("The review with id: "+id+"doesn't exist");	
		
		Tour tour = tourRepo.findByIdAndStatus(review.getTour().getId(), Status.COMPLETED).orElse(null);
				
		if(review.getUser().getId() != currentUserUtil.getUser().getId())
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("You are not allowed to make this request since the review belongs to a different account");
				
		if(tour == null)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour Id:"+review.getTour().getId()+" has either been Cancelled or is not Completed yet.");
		
		reviewRepo.deleteById(id);
		
		return ResponseEntity.ok("The review with id:"+id+" has been removed.");
	}

}
