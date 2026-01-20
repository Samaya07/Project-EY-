package com.sam.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.request.AddWishlistRequest;
import com.sam.dto.response.WishlistResponse;
import com.sam.enums.Status;
import com.sam.mapper.WishlistMapper;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.model.Wishlist;
import com.sam.repository.TourRepository;
import com.sam.repository.WishlistRepository;

import jakarta.validation.Valid;

@Service
public class WishlistServiceImpl implements WishlistService{

	@Autowired
	private WishlistRepository wishlistRepo;
	@Autowired
	private WishlistMapper wishlistMapper;
	@Autowired
	private CurrentUserUtil currentUserUtil;
	@Autowired
	private TourRepository tourRepo;
	
	@Override
	public ResponseEntity<?> addToWishlist(@Valid AddWishlistRequest request) {
		
		User authenticatedUser = currentUserUtil.getUser();
		Tour tour = tourRepo.findByIdAndStatus(request.getTourId(), Status.ACTIVE).orElse(null);
		
		if(authenticatedUser == null)
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("The user is not authenticated");
		
		if(tour == null)
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("The tour Id:"+request.getTourId()+" doesn't exist or has been cancelled.");
		
		Wishlist wishlist = wishlistMapper.addRequestToWishList(request, authenticatedUser, tour);
		Wishlist savedWishlist = wishlistRepo.save(wishlist);
		WishlistResponse response = wishlistMapper.toResponse(savedWishlist);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(response);
	}

	@Override
	public ResponseEntity<?> getAll() {
		
		User user = currentUserUtil.getUser();
		
		List<Wishlist> items = wishlistRepo.findAllByUserId(user.getId());
		
		if(items.isEmpty())
		{
			return ResponseEntity.ok("Wishlist is Empty");
		}
		
		List<WishlistResponse> responses = new ArrayList<>();
		
		for(Wishlist item : items)
			responses.add(wishlistMapper.toResponse(item));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> removeTour(Long id) {
		
		Wishlist wishlist = wishlistRepo.findById(id).orElse(null);
		
		if(wishlist == null)
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("The wishlist item with id: "+id+"doesn't exist");
		
		if(wishlist.getUser().getId() != currentUserUtil.getUser().getId())
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("You are not allowed to make this request since the wishlist item belongs to a different account");
		
		wishlistRepo.delete(wishlist);
		
		return ResponseEntity.status(HttpStatus.OK)
				.body("The wishlist item with id:"+id+" has been removed");
		
		
	}

}
