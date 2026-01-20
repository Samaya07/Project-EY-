package com.sam.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.sam.enums.PaymentMethod;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String username;
	
	@Column(unique=true)
	private String email;
	private String fullName;
	private String phoneNumber;
	private boolean enabled;
	private String password;
	private LocalDate createdAt;
	private LocalDate updatedAt;
	private boolean accountDeleted;
	
	private List<PaymentMethod> paymentMethods;
	
	@OneToMany(mappedBy="user", cascade=CascadeType.ALL)
	private List<Reservation> reservationHistory;
	
	@OneToMany(mappedBy="user", cascade=CascadeType.ALL, fetch=FetchType.EAGER)
	private Set<Authority> authorities;
		
	public User() {
		
	}
	public User(Long id, String username, String email, String fullName, String phoneNumber,
			String password) {
		super();
		this.id = id;
		this.username = username;
		this.email = email;
		this.fullName = fullName;
		this.phoneNumber = phoneNumber;
		this.password = password;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDate getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDate updatedAt) {
		this.updatedAt = updatedAt;
	}
	public List<PaymentMethod> getPaymentMethods() {
		return paymentMethods;
	}
	public void setPaymentMethods(List<PaymentMethod> paymentMethods) {
		this.paymentMethods = paymentMethods;
	}
	public List<Reservation> getReservationHistory() {
		return reservationHistory;
	}
	public void setReservationHistory(List<Reservation> reservationHistory) {
		this.reservationHistory = reservationHistory;
	}
	public Set<Authority> getAuthorities() {
		return authorities;
	}
	public void setAuthorities(Set<Authority> authorities) {
		this.authorities = authorities;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
	public boolean isAccountDeleted() {
		return accountDeleted;
	}
	public void setAccountDeleted(boolean accountDeleted) {
		this.accountDeleted = accountDeleted;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", username=" + username + ", email=" + email + ", fullName=" + fullName
				+ ", phoneNumber=" + phoneNumber + ", enabled=" + enabled + ", password=" + password
				+ ", confirmPassword=" + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt
				+ ", paymentMethods=" + paymentMethods + ", reservationHistory=" + reservationHistory + ", authorities="
				+ authorities + "]";
	}
	
	
	
	

}
