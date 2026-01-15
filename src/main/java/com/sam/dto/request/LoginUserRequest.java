package com.sam.dto.request;

import jakarta.validation.constraints.NotBlank;

public class LoginUserRequest {
	
	@NotBlank(message="Username cannot be blank")
	private String username;
	@NotBlank(message="Please enter your password")
	private String password;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
