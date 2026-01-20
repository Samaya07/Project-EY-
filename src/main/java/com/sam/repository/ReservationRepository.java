package com.sam.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sam.enums.Status;
import com.sam.model.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

	List<Reservation> findByUserId(Long userId);
	List<Reservation> findAllByUserId(Long userI);
	List<Reservation> findAllByStatusAndUserId(Status status, Long userId);
	List<Reservation> findAllByReservationDateGreaterThanEqualAndUserId(LocalDate date, Long userId);
	List<Reservation> findAllByReservationDateLessThanEqualAndUserId(LocalDate date, Long userId);
}
