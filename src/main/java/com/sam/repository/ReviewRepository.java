package com.sam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sam.model.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

	List<Review> findByUserId(Long userId);
	List<Review> findAllByUserId(Long userId);
	List<Review> findAllByTourId(Long tourId);
}
