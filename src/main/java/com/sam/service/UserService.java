package com.sam.service;


import org.springframework.http.ResponseEntity;

import com.sam.dto.request.ChangePassRequest;
import com.sam.dto.request.SignupUserRequest;
import com.sam.dto.request.UpdateUserRequest;
import com.sam.exception.UserNotFoundException;

import jakarta.validation.Valid;

public interface UserService {

	ResponseEntity<?> addUser(SignupUserRequest request);

	ResponseEntity<?> getAll();

	ResponseEntity<?> getById(Long id) throws UserNotFoundException;

	ResponseEntity<?> getByEmail(String email) throws UserNotFoundException;

	ResponseEntity<?> getByUsername(String username) throws UserNotFoundException;

	ResponseEntity<?> updateUser(@Valid UpdateUserRequest request);

	ResponseEntity<?> changePass(@Valid ChangePassRequest request);

	ResponseEntity<?> deleteUser();

	ResponseEntity<?> getMyProfile();

}
