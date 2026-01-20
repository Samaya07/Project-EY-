package com.sam.mapper;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.sam.dto.request.CreateRefundRequest;
import com.sam.dto.response.RefundResponse;
import com.sam.model.Refund;
import com.sam.model.Reservation;
import com.sam.repository.ReservationRepository;

@Component
public class RefundMapper {
	
	@Autowired
	private ReservationRepository reservationRepo;
	
	public Refund createRequestToRefund(CreateRefundRequest request)
	{
		Refund refund = new Refund();
		
		Reservation reserve = reservationRepo.findById(request.getReservationId()).orElse(null);
		if(reserve == null) return null;
	
		refund.setAmount(request.getAmount());
		refund.setRefundDate(LocalDate.now());
		refund.setRefundId(request.getRefundId());
		refund.setReservation(reserve);
		
		return refund;
		
	}
	
	public RefundResponse toResponse(Refund refund)
	{
		RefundResponse response = new RefundResponse();
		
		response.setId(refund.getId());
		response.setAmount(refund.getAmount());
		response.setRefundDate(refund.getRefundDate());
		response.setRefundId(refund.getRefundId());
		response.setReservationId(refund.getReservation().getId());
		response.setStatus(refund.getRefundStatus());
		
		return response;
	}

}
