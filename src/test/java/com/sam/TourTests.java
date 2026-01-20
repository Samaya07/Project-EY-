package com.sam;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.ResponseEntity;

import com.sam.dto.request.CreateTourRequest;
import com.sam.dto.request.UpdateTourRequest;
import com.sam.dto.response.TourResponse;
import com.sam.enums.Status;
import com.sam.exception.TourNotFoundException;
import com.sam.mapper.TourMapper;
import com.sam.model.Tour;
import com.sam.repository.TourRepository;
import com.sam.service.TourServiceImpl;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class TourTests {

    @InjectMocks
    private TourServiceImpl tourService;

    @Mock
    private TourRepository tourRepository;

    @Mock
    private TourMapper tourMapper; 

    @Test
    void testCreateTour_Success() {
        CreateTourRequest request = new CreateTourRequest("Swiss Adventure", "Amazing tour...", 
                "Switzerland", 50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        
        Tour tour = new Tour(1L, "Swiss Adventure", "...", "Switzerland", 50000.0, 
                LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        
        TourResponse mockResponse = new TourResponse();
        mockResponse.setTitle("Swiss Adventure");
        mockResponse.setDestination("Switzerland");

        when(tourMapper.createRequestToTour(any(CreateTourRequest.class))).thenReturn(tour);
        
        when(tourRepository.save(any(Tour.class))).thenReturn(tour);
        
        when(tourMapper.toResponse(any(Tour.class))).thenReturn(mockResponse);

        ResponseEntity<?> response = tourService.addTour(request);
        TourResponse result = (TourResponse) response.getBody();

        assertNotNull(result);
        assertEquals("Swiss Adventure", result.getTitle());
        verify(tourRepository, times(1)).save(any(Tour.class));
    }

    @Test
    void testGetAllTours_Success() {
        Tour tour1 = new Tour(1L, "Tour 1", "Desc 1", "Italy", 50000.0, 
                LocalDate.of(2026, 6, 15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        
        TourResponse resp1 = new TourResponse();
        resp1.setTitle("Tour 1");

        when(tourRepository.findAll()).thenReturn(Arrays.asList(tour1));
        when(tourMapper.toResponse(any(Tour.class))).thenReturn(resp1);

        ResponseEntity<?> response = tourService.getAll();
        
        assertTrue(response.getBody() instanceof List, "Expected a List but got: " + response.getBody());
        List<TourResponse> result = (List<TourResponse>) response.getBody();

        assertEquals(1, result.size());
        assertEquals("Tour 1", result.get(0).getTitle());
    }


    @Test
    void testUpdateTour_Success() throws TourNotFoundException {
        UpdateTourRequest request = new UpdateTourRequest(1L, 75000.0);
        Tour tour = new Tour(1L, "Tour 1", "Desc 1", "Italy", 50000.0, 
                LocalDate.of(2026, 6, 15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        
        TourResponse mockResponse = new TourResponse();
        mockResponse.setId(1L);
        mockResponse.setPricePerPerson(75000.0);

        when(tourRepository.findById(1L)).thenReturn(Optional.of(tour));
        when(tourRepository.save(any(Tour.class))).thenReturn(tour);
        when(tourMapper.toResponse(any(Tour.class))).thenReturn(mockResponse);

        ResponseEntity<?> response = tourService.updateTour(request);
        TourResponse result = (TourResponse) response.getBody();

        assertNotNull(result);
        assertEquals(75000.0, result.getPricePerPerson());
        verify(tourRepository).save(any(Tour.class));
    }


    @Test
    void testDeleteTour_Success() throws TourNotFoundException {
        Tour tour = new Tour(1L, "Delete Tour", "...", "Italy", 50000.0, 
                LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        
        when(tourRepository.findById(1L)).thenReturn(Optional.of(tour));
        when(tourRepository.save(any(Tour.class))).thenReturn(tour);

        tourService.deleteTour(1L);

        verify(tourRepository).findById(1L);
        verify(tourRepository, times(1)).save(any(Tour.class));
        assertEquals(Status.CANCELLED, tour.getStatus());
    }
}

