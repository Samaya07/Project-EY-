package com.sam.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.sam.dto.request.CreateReviewRequest;
import com.sam.dto.request.UpdateReviewRequest;
import com.sam.dto.response.ReviewResponse;
import com.sam.model.Review;
import com.sam.model.Tour;
import com.sam.model.User;

@Component
public class ReviewMapper {
	
	
	public Review createRequestToReview(CreateReviewRequest request, User user, Tour tour)
	{
		Review review = new Review();
		
		review.setTour(tour);
		review.setUser(user);
		review.setRating(request.getRating());
		review.setComment(request.getComment());
		review.setReviewDate(LocalDate.now());
		
		return review;
	}
	
	public Review updateRequestToReview(UpdateReviewRequest request, Review review, Tour tour)
	{	
		review.setTour(tour);
		if(request.getRating()!= null) review.setRating(request.getRating());
		if(request.getComment()!= null) review.setComment(request.getComment());
		review.setUpdatedAt(LocalDate.now());
		
		return review;
	}
	
	public ReviewResponse toResponse(Review review)
	{
		ReviewResponse response = new ReviewResponse();
		
		response.setId(review.getId());
		response.setUserId(review.getUser().getId());
		response.setTourId(review.getTour().getId());
		response.setRating(review.getRating());
		response.setComment(review.getComment());
		response.setReviewDate(review.getReviewDate());
		
		return response;
	}

}
