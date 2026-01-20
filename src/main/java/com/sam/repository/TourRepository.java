package com.sam.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sam.enums.Status;
import com.sam.model.Tour;

@Repository
public interface TourRepository extends JpaRepository<Tour, Long> {
	
	List<Tour> findAllByStatus(Status status);
	
	Optional<Tour> findByIdAndStatus(Long id, Status status);

	List<Tour> findAllByPricePerPersonLessThanEqual(Double price);

	List<Tour> findAllByStartDateGreaterThanEqual(LocalDate startDate);

	List<Tour> findAllByDestination(String destination);

	List<Tour> findAllByAvailableSlotsGreaterThanEqual(Long id);

	List<Tour> findAllByDurationDaysLessThanEqual(Integer duration);

}
