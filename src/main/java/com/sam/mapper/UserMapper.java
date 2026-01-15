package com.sam.mapper;

import org.springframework.stereotype.Component;

import com.sam.dto.request.LoginUserRequest;
import com.sam.dto.request.SignupUserRequest;
import com.sam.dto.request.UpdateUserRequest;
import com.sam.dto.response.UserResponse;
import com.sam.model.User;

@Component
public class UserMapper {

	public User createRequestToUser(SignupUserRequest request)
	{
		User user = new User();
		
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setFullName(request.getFullName());
		user.setPhoneNumber(request.getPhoneNumber());
		user.setPassword(request.getPassword());
		user.setConfirmPassword(request.getConfirmPassword());
		user.setCreatedAt(request.getCreatedAt());
		
		return user;
	}
	
	public User loginRequestToUser(LoginUserRequest request)
	{
		User user = new User();
		
		user.setUsername(request.getUsername());
		user.setPassword(request.getPassword());
		
		return user;
	}
	
	public User updateRequestToUser(UpdateUserRequest request)
	{
		User user = new User();
		
		user.setId(request.getId());
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setFullName(request.getFullName());
		user.setPhoneNumber(request.getPhoneNumber());
		user.setUpdatedAt(request.getUpdatedAt());
		
		return user;
	}
	
	public UserResponse toResponse(User user)
	{
		UserResponse response = new UserResponse();
		
		response.setId(user.getId());
		response.setUsername(user.getUsername());
		response.setEmail(user.getEmail());
		response.setFullName(user.getFullName());
		response.setPhoneNumber(user.getPhoneNumber());
		response.setRole(user.getRole());
		
		return response;
	}
}
