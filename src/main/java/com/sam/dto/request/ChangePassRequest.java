package com.sam.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ChangePassRequest {
	
	
	@NotBlank(message="Please enter the old password")
	private String oldPassword;
	
	@NotBlank(message="Please enter your password")
	@Size(min=8, message="Your password must be 8 characters")
	@Pattern(
			regexp="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$",
			message="Password must contain atleast one digit, uppercase, lowercase, and special character"
			)
	private String newPassword;
	
	public ChangePassRequest(@NotBlank(message = "Please enter the old password") String oldPassword,
			@NotBlank(message = "Please enter your password") @Size(min = 8, message = "Your password must be 8 characters") @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$", message = "Password must contain atleast one digit, uppercase, lowercase, and special character") String newPassword) {
		super();
		this.oldPassword = oldPassword;
		this.newPassword = newPassword;
	}
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	
	

}
