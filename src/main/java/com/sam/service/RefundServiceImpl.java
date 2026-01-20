package com.sam.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.response.RefundResponse;
import com.sam.mapper.RefundMapper;
import com.sam.model.Refund;
import com.sam.model.User;
import com.sam.repository.RefundRepository;

@Service
public class RefundServiceImpl implements RefundService{

	@Autowired
	private RefundRepository refundRepo;
	@Autowired
	private CurrentUserUtil currentUserUtil;
	@Autowired
	private RefundMapper refundMapper;
	
	@Override
	public ResponseEntity<?> getAll() {
		
		User user = currentUserUtil.getUser();
		List<Refund> refunds = refundRepo.findAllByUserId(user.getId());
		
		if(refunds.isEmpty())
		{
			return ResponseEntity.ok("No refunds made yet");
		}
		
		List<RefundResponse> responses = new ArrayList<>();
		
		for(Refund refund : refunds)
			responses.add(refundMapper.toResponse(refund));
		
		return ResponseEntity.ok(responses);
	}

}
