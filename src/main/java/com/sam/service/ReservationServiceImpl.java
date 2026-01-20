package com.sam.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.request.CreateReservationRequest;
import com.sam.dto.request.UpdateReservationRequest;
import com.sam.dto.response.PaymentResponse;
import com.sam.dto.response.RefundResponse;
import com.sam.dto.response.ReservationResponse;
import com.sam.enums.PaymentMethod;
import com.sam.enums.Status;
import com.sam.exception.ReservationNotFoundException;
import com.sam.exception.TourNotFoundException;
import com.sam.mapper.PaymentMapper;
import com.sam.mapper.RefundMapper;
import com.sam.mapper.ReservationMapper;
import com.sam.model.Payment;
import com.sam.model.Refund;
import com.sam.model.Reservation;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.repository.PaymentRepository;
import com.sam.repository.RefundRepository;
import com.sam.repository.ReservationRepository;
import com.sam.repository.TourRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Service
public class ReservationServiceImpl implements ReservationService {
	
	@Autowired
	private ReservationRepository reservationRepo;
	@Autowired
	private PaymentRepository paymentRepo;
	@Autowired
	private ReservationMapper reservationMapper;
	@Autowired
	private PaymentMapper paymentMapper;
	@Autowired
	private CurrentUserUtil currentUserUtil;
	@Autowired
	private RefundMapper refundMapper;
	@Autowired
	private RefundRepository refundRepo;
	@Autowired
	private TourRepository tourRepo;
	
	@Override
	@Transactional
	public ResponseEntity<?> addReservation(CreateReservationRequest request) throws TourNotFoundException {
		
		User authenticatedUser = currentUserUtil.getUser();
		Tour tour = tourRepo.findByIdAndStatus(request.getTourId(), Status.ACTIVE)
				.orElseThrow(() -> new TourNotFoundException("The tour with given id doesn't exist or has been removed"));
		
		if(authenticatedUser == null)
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("The user is not authenticated");
				
		if(tour == null)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour Id:"+request.getTourId()+" either doesnt exist or has been cancelled");
		
		if(tour.getAvailableSlots() == 0)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour is fully booked, there are no slots left.");
		
		if(tour.getAvailableSlots() < request.getNumberOfPersons())
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Not enough available slots, the number of slots left are: "+tour.getAvailableSlots());
		
		Reservation reserve = reservationMapper.createRequestToReservation(request, authenticatedUser, tour);
		Reservation savedReservation = reservationRepo.save(reserve);
		ReservationResponse reserveResponse = reservationMapper.toResponse(savedReservation);
		
		tour.setAvailableSlots(tour.getAvailableSlots() - savedReservation.getNumberOfPersons());
		if(tour.getAvailableSlots() == 0)
		{
			tour.setStatus(Status.FULL);
		}
		tourRepo.save(tour);
		
		Payment payment = new Payment();
		
		payment.setReservation(savedReservation);
		payment.setAmount(savedReservation.getTotalPrice());
		payment.setTransactionId(RandomStringUtils.randomAlphanumeric(8));
		payment.setUser(authenticatedUser);
		payment.setPaymentDate(LocalDate.now());
		payment.setPaymentMethod(PaymentMethod.UPI);
		payment.setPaymentStatus(Status.COMPLETED);
		
		Payment savedPayment = paymentRepo.save(payment);
		PaymentResponse paymentResponse = paymentMapper.toResponse(savedPayment);
		
		Map<String, Object> response = new HashMap<>();
		    
		response.put("reservation", reserveResponse);
		response.put("payment", paymentResponse);
		    
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@Override
	public ResponseEntity<?> getAll() {
				
		User user = currentUserUtil.getUser();
		List<Reservation> reservations = reservationRepo.findAllByUserId(user.getId());
		
		if(reservations.isEmpty())
		{
			return ResponseEntity.ok("No reservations yet");
		}
		
		List<ReservationResponse> responses = new ArrayList<>();
		
		for(Reservation reservation : reservations)
			responses.add(reservationMapper.toResponse(reservation));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getById(Long id) throws ReservationNotFoundException {
		
		Reservation reservation = reservationRepo.findById(id)
				.orElseThrow(() -> new ReservationNotFoundException("The reservation with given id doesnt exist"));
		
		if(reservation.getUser().getId() != currentUserUtil.getUser().getId())
		{
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("You are not allowed to make this request since the reservation belongs to a different account");
		}
		
		ReservationResponse response = reservationMapper.toResponse(reservation);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> updateReservation(@Valid UpdateReservationRequest request) throws ReservationNotFoundException {
		
		Reservation reservation = reservationRepo.findById(request.getId())
				.orElseThrow(() -> new ReservationNotFoundException("The reservation with given id doesnt exist"));
		
		if(reservation.getUser().getId() != currentUserUtil.getUser().getId())
		{
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("You are not allowed to make this request since the reservation belongs to a different account");
		}
		Integer prevNoOfPersons = reservation.getNumberOfPersons();
		
		Tour tour = tourRepo.findByIdAndStatus(reservation.getTour().getId(), Status.ACTIVE).orElse(null);
		
		if(tour == null)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
				.body("The tour Id:"+reservation.getTour().getId()+" either doesnt exist or has been cancelled");
		
		Reservation updatedReservation = reservationMapper.updateRequestToReservation(request, reservation);
		Reservation savedReservation = reservationRepo.save(updatedReservation);
		ReservationResponse response = reservationMapper.toResponse(savedReservation);
		
		tour.setAvailableSlots(tour.getAvailableSlots() + prevNoOfPersons - savedReservation.getNumberOfPersons());
		tourRepo.save(tour);
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> cancelReservation(Long id) throws ReservationNotFoundException {
		
		Reservation reservation = reservationRepo.findById(id)
				.orElseThrow(() -> new ReservationNotFoundException("The reservation with given id doesnt exist"));
		User authenticatedUser = currentUserUtil.getUser();
		Tour tour = tourRepo.findByIdAndStatus(reservation.getTour().getId(), Status.ACTIVE).orElse(null);
		
		if(authenticatedUser == null)
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body("The user is not authenticated");
		
		if(reservation.getUser().getId() != authenticatedUser.getId())
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("You are not allowed to make this request since the reservation belongs to a different account");
		
		if(tour == null)
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body("The tour Id:"+reservation.getTour().getId()+" either doesnt exist or has been cancelled");
		
		reservation.setStatus(Status.CANCELLED);
		Reservation savedReservation = reservationRepo.save(reservation);
		ReservationResponse reserveResponse = reservationMapper.toResponse(savedReservation);
		
		tour.setAvailableSlots(tour.getAvailableSlots() + reservation.getNumberOfPersons());
		tourRepo.save(tour);
		
		Refund refund = new Refund();
		
		refund.setAmount(reservation.getTotalPrice());
		refund.setRefundDate(LocalDate.now());
		refund.setReservation(reservation);
		refund.setRefundId(RandomStringUtils.randomAlphanumeric(8));
		refund.setUser(authenticatedUser);
		refund.setRefundStatus(Status.PENDING);
		
		Refund savedRefund = refundRepo.save(refund);
		RefundResponse refundResponse = refundMapper.toResponse(savedRefund);
		
		Map<String, Object> response = new HashMap<>();
	    
		response.put("reservation", reserveResponse);
		response.put("refund", refundResponse);
		    
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	@Override
	public ResponseEntity<?> getByStatus(Status status) {
		
		Long userId = currentUserUtil.getUser().getId();
		List<Reservation> reservations = reservationRepo.findAllByStatusAndUserId(status, userId);
		
		if(reservations.isEmpty())
		{
			return ResponseEntity.ok("No reservations yet with the given filter.");
		}
		
		List<ReservationResponse> responses = new ArrayList<>();
		
		for(Reservation reservation : reservations)
			responses.add(reservationMapper.toResponse(reservation));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getByReserveDateGreaterThan(LocalDate date) {
		
		Long userId = currentUserUtil.getUser().getId();
		List<Reservation> reservations = reservationRepo.findAllByReservationDateGreaterThanEqualAndUserId(date, userId);
		
		if(reservations.isEmpty())
		{
			return ResponseEntity.ok("No reservations yet with the given filter.");
		}
		
		List<ReservationResponse> responses = new ArrayList<>();
		
		for(Reservation reservation : reservations)
			responses.add(reservationMapper.toResponse(reservation));
		
		return ResponseEntity.ok(responses);
	}

	public ResponseEntity<?> getByReserveDateLessThan(LocalDate date) {
		
		Long userId = currentUserUtil.getUser().getId();
		List<Reservation> reservations = reservationRepo.findAllByReservationDateLessThanEqualAndUserId(date, userId);
		
		if(reservations.isEmpty())
		{
			return ResponseEntity.ok("No reservations yet with the given filter.");
		}
		
		List<ReservationResponse> responses = new ArrayList<>();
		
		for(Reservation reservation : reservations)
			responses.add(reservationMapper.toResponse(reservation));
		
		return ResponseEntity.ok(responses);
	}
}
