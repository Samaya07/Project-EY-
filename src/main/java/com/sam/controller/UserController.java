package com.sam.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sam.dto.request.ChangePassRequest;
import com.sam.dto.request.SignupUserRequest;
import com.sam.dto.request.UpdateUserRequest;
import com.sam.exception.UserNotFoundException;
import com.sam.service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	@PostMapping("/signup")
	public ResponseEntity<?> addUser(@Valid @RequestBody SignupUserRequest request)
	{
		return userService.addUser(request);
	}
	
	@GetMapping("/user/viewProfile")
	public ResponseEntity<?> viewProfile()
	{
		return userService.getMyProfile();
	}
	@GetMapping("/admin")
	public ResponseEntity<?> getAll()
	{
		return userService.getAll();
	}
	
	@GetMapping("/admin/id/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) throws UserNotFoundException
	{
		return userService.getById(id);
	}
	
	@GetMapping("/admin/email/{email}")
	public ResponseEntity<?> getByEmail(@PathVariable String email) throws UserNotFoundException
	{
		return userService.getByEmail(email);
	}
	
	@GetMapping("/admin/username/{username}")
	public ResponseEntity<?> getByUsername(@PathVariable String username) throws UserNotFoundException
	{
		return userService.getByUsername(username);
	}
	
	@PutMapping("/user/userProfile")
	public ResponseEntity<?> updateUser(@Valid @RequestBody UpdateUserRequest request)
	{
		return userService.updateUser(request);
	}
	
	@PutMapping("/user/changePass")
	public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePassRequest request)
	{
		return userService.changePass(request);
	}
	
	@PutMapping("/user/delete")
	public ResponseEntity<?> deleteUser()
	{
		return userService.deleteUser();
	}
}
