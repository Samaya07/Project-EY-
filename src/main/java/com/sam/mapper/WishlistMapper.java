package com.sam.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.sam.dto.request.AddWishlistRequest;
import com.sam.dto.response.WishlistResponse;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.model.Wishlist;

@Component
public class WishlistMapper {
		
	public Wishlist addRequestToWishList(AddWishlistRequest request, User user, Tour tour)
	{
		Wishlist wl = new Wishlist();
		
		wl.setUser(user);
		wl.setTour(tour);
		wl.setAddedAt(LocalDate.now());
		
		return wl;
	}
	 
	public WishlistResponse toResponse(Wishlist wl)
	{
		WishlistResponse response = new WishlistResponse();
		
		response.setId(wl.getId());
		response.setUserId(wl.getUser().getId());
		response.setTourId(wl.getTour().getId());
		
		return response;
	}

}
