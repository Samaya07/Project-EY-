package com.sam.mapper;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sam.dto.request.CreatePaymentRequest;
import com.sam.dto.response.PaymentResponse;
import com.sam.model.Payment;
import com.sam.model.Reservation;
import com.sam.model.User;
import com.sam.repository.ReservationRepository;

@Component
public class PaymentMapper {

	@Autowired
	private ReservationRepository reservationRepo;
	
	public Payment createRequestToPayment(CreatePaymentRequest request, User user)
	{
		Payment payment = new Payment();
		
		Reservation reserve = reservationRepo.findById(request.getReservationId()).orElse(null);
		if(reserve == null) return null;
	
		payment.setAmount(request.getAmount());
		payment.setPaymentDate(LocalDate.now());
		payment.setPaymentMethod(request.getPaymentMethod());
		payment.setTransactionId(request.getTransactionId());
		payment.setReservation(reserve);
		payment.setUser(user);
		
		return payment;
		
	}
	
	public PaymentResponse toResponse(Payment payment)
	{
		PaymentResponse response = new PaymentResponse();
		
		response.setId(payment.getId());
		response.setAmount(payment.getAmount());
		response.setPaymentDate(payment.getPaymentDate());
		response.setPaymentMethod(payment.getPaymentMethod());
		response.setStatus(payment.getPaymentStatus());
		response.setTransactionId(payment.getTransactionId());
		response.setReservationId(payment.getReservation().getId());
		response.setUserId(payment.getUser().getId());
		
		return response;
	}
}
