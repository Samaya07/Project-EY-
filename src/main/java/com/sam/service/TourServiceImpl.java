package com.sam.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sam.dto.request.CreateTourRequest;
import com.sam.dto.request.UpdateTourRequest;
import com.sam.dto.response.TourResponse;
import com.sam.enums.Status;
import com.sam.exception.TourNotFoundException;
import com.sam.mapper.TourMapper;
import com.sam.model.Tour;
import com.sam.repository.TourRepository;

import jakarta.validation.Valid;

@Service
public class TourServiceImpl implements TourService {
	
	@Autowired
	private TourRepository tourRepo;
	@Autowired
	private TourMapper tourMapper;
	
	@Override
	public ResponseEntity<?> addTour(CreateTourRequest request) {
		
		Tour tour = tourMapper.createRequestToTour(request);
		Tour savedTour = tourRepo.save(tour);
		TourResponse response = tourMapper.toResponse(savedTour);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@Override
	public ResponseEntity<?> getAll() {
		
		List<Tour> tours = tourRepo.findAllByStatus(Status.ACTIVE);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No tours created yet");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getById(Long id) throws TourNotFoundException {
		
		Tour tour = tourRepo.findById(id).orElseThrow(() -> new TourNotFoundException("The tour with given id doesn't exist"));
		
		TourResponse response = tourMapper.toResponse(tour);
		
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> updateTour(@Valid UpdateTourRequest request) throws TourNotFoundException {
		
		Tour tour = tourRepo.findById(request.getId()).orElseThrow(() -> new TourNotFoundException("The tour with given id doesn't exist"));
		
		Tour updatedTour = tourMapper.updateRequestToTour(request, tour);
		Tour savedTour = tourRepo.save(updatedTour);
		TourResponse response = tourMapper.toResponse(savedTour);
		
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> deleteTour(Long id) throws TourNotFoundException{
		
		Tour tour = tourRepo.findById(id).orElseThrow(() -> new TourNotFoundException("The tour with given id doesn't exist"));
		
		tour.setStatus(Status.CANCELLED);
		Tour savedTour = tourRepo.save(tour);
		TourResponse response = tourMapper.toResponse(savedTour);
		
		return ResponseEntity.ok(response);
	}

	@Override
	public ResponseEntity<?> getBySlots(Long id) {
	
		List<Tour> tours = tourRepo.findAllByAvailableSlotsGreaterThanEqual(id);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No filters with the given filter");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);		
	}

	@Override
	public ResponseEntity<?> getByDestination(String destination) {
		
		List<Tour> tours = tourRepo.findAllByDestination(destination);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No filters with the given filter");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
		
	}

	@Override
	public ResponseEntity<?> getByStartDate(LocalDate startDate) {
		
		List<Tour> tours = tourRepo.findAllByStartDateGreaterThanEqual(startDate);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No filters with the given filter");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getByPrice(Double price) {
		
		List<Tour> tours = tourRepo.findAllByPricePerPersonLessThanEqual(price);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No filters with the given filter");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getByDuration(Integer duration) {

		List<Tour> tours = tourRepo.findAllByDurationDaysLessThanEqual(duration);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No filters with the given filter");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getByStatus(Status status) {

		List<Tour> tours = tourRepo.findAllByStatus(status);
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No filters with the given filter");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
	}

	@Override
	public ResponseEntity<?> getAllAdmin() {
		
		List<Tour> tours = tourRepo.findAll();
		
		if(tours.isEmpty())
		{
			return ResponseEntity.ok("No tours created yet");
		}
		
		List<TourResponse> responses = new ArrayList<>();
		
		for(Tour tour : tours)
			responses.add(tourMapper.toResponse(tour));
		
		return ResponseEntity.ok(responses);
	}
	

}
