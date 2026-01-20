package com.sam.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public class UpdateUserRequest {
	
	private String fullName;
	
	@Email(message="Email should be a valid format")
	private String email;
	
	@Pattern(regexp="^[789]\\d{9}$", message="Phone number is invalid")
	private String phoneNumber;
	

	public UpdateUserRequest(String fullName) {
		super();
		this.fullName = fullName;
	}
	
	public UpdateUserRequest() {
		super();
	}

	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	

}
