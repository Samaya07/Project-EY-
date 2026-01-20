package com.sam.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Wishlist {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="userId", nullable=false)
	private User user;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="tourId", nullable=false)
	private Tour tour;
	
	private LocalDate addedAt;
	
	
	public Wishlist() {
		
	}
	public Wishlist(Long id, User user, Tour tour) {
		super();
		this.id = id;
		this.user = user;
		this.tour = tour;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Tour getTour() {
		return tour;
	}
	public void setTour(Tour tour) {
		this.tour = tour;
	}
	public LocalDate getAddedAt() {
		return addedAt;
	}
	public void setAddedAt(LocalDate addedAt) {
		this.addedAt = addedAt;
	}
	
	

}
