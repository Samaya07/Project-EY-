package com.sam.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.request.ChangePassRequest;
import com.sam.dto.request.SignupUserRequest;
import com.sam.dto.request.UpdateUserRequest;
import com.sam.dto.response.UserResponse;
import com.sam.exception.UserNotFoundException;
import com.sam.mapper.UserMapper;
import com.sam.model.User;
import com.sam.repository.UserRepository;

import jakarta.validation.Valid;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private UserMapper userMapper;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private CurrentUserUtil currentUserUtil;

	@Override
	public ResponseEntity<?> addUser(SignupUserRequest request) {
		
		if(userRepository.existsByUsername(request.getUsername()))
		{
			return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists");
		}
		
		if(!(request.getPassword().equals(request.getConfirmPassword())))
		{
			return ResponseEntity.status(HttpStatus.CONFLICT).body("The password and confirm password do not match");
		}
		
		try {
		User user = userMapper.createRequestToUser(request);
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		
		User savedUser = userRepository.save(user);
		UserResponse response = userMapper.toResponse(savedUser);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(response);
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error because: " + e.getMessage());
		}		
	}

	@Override
	public ResponseEntity<?> getMyProfile() {
		
		User currUser = currentUserUtil.getUser();
		
		if(currUser == null) 
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body("You are not authenticated");
		
		UserResponse response = userMapper.toResponse(currUser);
		
		return ResponseEntity.ok(response);
	}
	
	@Override
	public ResponseEntity<?> getAll() {
		
		
		List<User> users = userRepository.findAll();
		
		if(users.isEmpty())
		{
			return ResponseEntity.ok("No users registered yet");
		}
		
		List<UserResponse> responses = new ArrayList<>();
		
		for(User user : users)
			responses.add(userMapper.toResponse(user));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getById(Long id) throws UserNotFoundException {
		
		User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("The user with given id doesn't exist"));
		
		UserResponse response = userMapper.toResponse(user);
		
		return ResponseEntity.ok(response);
		
	}

	@Override
	public ResponseEntity<?> getByEmail(String email) throws UserNotFoundException {
		
		User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("The user with given email doesn't exist"));
		
		UserResponse response = userMapper.toResponse(user);
		
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> getByUsername(String username) throws UserNotFoundException {
		
		User user = userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException("The user with given username doesn't exist"));
		
		UserResponse response = userMapper.toResponse(user);
		
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> updateUser(@Valid UpdateUserRequest request) {
		
		User currUser = currentUserUtil.getUser();
		
		if(currUser == null) 
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body("You are not authenticated");
		
		User updatedUser = userMapper.updateRequestToUser(request, currUser, currUser.getId());
		User savedUser = userRepository.save(updatedUser);
		UserResponse response = userMapper.toResponse(savedUser);
		
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> changePass(@Valid ChangePassRequest request) {
		
		User currUser = currentUserUtil.getUser();
		
		if(currUser == null) 
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body("You are not authenticated");
		
		
		if(!passwordEncoder.matches(request.getOldPassword(), currUser.getPassword()))
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("The given password doesnt match the existing password");
		
		currUser.setPassword(passwordEncoder.encode(request.getNewPassword()));
		userRepository.save(currUser);
		
		return ResponseEntity.ok("The password has been updated");
		
	}

	@Override
	public ResponseEntity<?> deleteUser() {
		
		User currUser = currentUserUtil.getUser();
		
		if(currUser == null) 
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body("You are not authenticated");
		
		currUser.setAccountDeleted(true);
		userRepository.save(currUser);
		
		return ResponseEntity.ok("The user with id:"+currUser.getId()+" has been deleted");
	}


}
