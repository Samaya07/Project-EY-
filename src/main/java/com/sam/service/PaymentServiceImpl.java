package com.sam.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.response.PaymentResponse;
import com.sam.mapper.PaymentMapper;
import com.sam.model.Payment;
import com.sam.model.User;
import com.sam.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService{

	@Autowired
	private PaymentRepository paymentRepo;
	@Autowired
	private CurrentUserUtil currentUserUtil;
	@Autowired
	private PaymentMapper paymentMapper;
	
	@Override
	public ResponseEntity<?> getAll() {
		
		User user = currentUserUtil.getUser();
		List<Payment> payments = paymentRepo.findAllByUserId(user.getId());
		
		if(payments.isEmpty())
		{
			return ResponseEntity.ok("No payments made yet");
		}
		
		List<PaymentResponse> responses = new ArrayList<>();
		
		for(Payment payment : payments)
			responses.add(paymentMapper.toResponse(payment));
		
		return ResponseEntity.ok(responses);
	}

}
