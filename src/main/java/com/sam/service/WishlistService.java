package com.sam.service;

import org.springframework.http.ResponseEntity;

import com.sam.dto.request.AddWishlistRequest;

import jakarta.validation.Valid;

public interface WishlistService {

	ResponseEntity<?> addToWishlist(@Valid AddWishlistRequest request);

	ResponseEntity<?> getAll();

	ResponseEntity<?> removeTour(Long id);

}
