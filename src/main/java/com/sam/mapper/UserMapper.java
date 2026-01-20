package com.sam.mapper;

import java.time.LocalDate;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.sam.dto.request.LoginUserRequest;
import com.sam.dto.request.SignupUserRequest;
import com.sam.dto.request.UpdateUserRequest;
import com.sam.dto.response.UserResponse;
import com.sam.model.Authority;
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
		user.setEnabled(true);
		user.setCreatedAt(LocalDate.now());
		Authority authority = new Authority();
		authority.setAuthority(request.getRole());
		authority.setUser(user);
		
		user.setAuthorities(Set.of(authority));
		
		return user;
	}
	
	public User loginRequestToUser(LoginUserRequest request)
	{
		User user = new User();
		
		user.setUsername(request.getUsername());
		user.setPassword(request.getPassword());
		
		return user;
	}
	
	public User updateRequestToUser(UpdateUserRequest request, User user, Long userId)
	{	
		if(request.getEmail()!=null) user.setEmail(request.getEmail());
		if(request.getFullName()!=null) user.setFullName(request.getFullName());
		if(request.getPhoneNumber()!=null) user.setPhoneNumber(request.getPhoneNumber());
		user.setUpdatedAt(LocalDate.now());
		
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
		
		return response;
	}
}
