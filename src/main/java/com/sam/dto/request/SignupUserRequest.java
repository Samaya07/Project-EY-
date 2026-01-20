package com.sam.dto.request;


import com.sam.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class SignupUserRequest {

	@NotBlank(message="Username cannot be blank")
	private String username;
	
	@Email(message="Email should be a valid format")
	private String email;
	private String fullName;
	
	@Pattern(regexp="^[789]\\d{9}$", message="Phone number is invalid")
	private String phoneNumber;
	
	@NotBlank(message="Please enter your password")
	@Size(min=8, message="Your password must be 8 characters")
	@Pattern(
			regexp="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$",
			message="Password must contain atleast one digit, uppercase, lowercase, and special character"
			)
	private String password;
	private String confirmPassword;
	
	private Role role;
	
	
	public SignupUserRequest(@NotBlank(message = "Username cannot be blank") String username,
			@Email(message = "Email should be a valid format") String email, String fullName,
			@Pattern(regexp = "^[789]\\d{9}$", message = "Phone number is invalid") String phoneNumber,
			@NotBlank(message = "Please enter your password") @Size(min = 8, message = "Your password must be 8 characters") @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$", message = "Password must contain atleast one digit, uppercase, lowercase, and special character") String password,
			String confirmPassword, Role role) {
		super();
		this.username = username;
		this.email = email;
		this.fullName = fullName;
		this.phoneNumber = phoneNumber;
		this.password = password;
		this.confirmPassword = confirmPassword;
		this.role = role;
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	
	
}
