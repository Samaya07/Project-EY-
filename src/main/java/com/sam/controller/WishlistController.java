package com.sam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sam.dto.request.AddWishlistRequest;
import com.sam.service.WishlistService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user/wishlist")
public class WishlistController {
	
	@Autowired
	private WishlistService wishlistService;
	
	@PostMapping
	public ResponseEntity<?> addToWishlist(@Valid @RequestBody AddWishlistRequest request)
	{
		return wishlistService.addToWishlist(request);
	}
	
	@GetMapping
	public ResponseEntity<?> getAll()
	{
		return wishlistService.getAll();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> removeTour(@PathVariable Long id)
	{
		return wishlistService.removeTour(id);
	}

}
