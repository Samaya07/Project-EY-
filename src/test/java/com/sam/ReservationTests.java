package com.sam;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.sam.dto.request.CreateReservationRequest;
import com.sam.dto.request.UpdateReservationRequest;
import com.sam.dto.response.ReservationResponse;
import com.sam.enums.Status;
import com.sam.exception.ReservationNotFoundException;
import com.sam.exception.TourNotFoundException;
import com.sam.model.Reservation;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.repository.ReservationRepository;
import com.sam.repository.TourRepository;
import com.sam.repository.UserRepository;
import com.sam.service.ReservationServiceImpl;

@ExtendWith(MockitoExtension.class)
class ReservationTests {

	 //Reservation tests

    @InjectMocks
    private ReservationServiceImpl reservationService;

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private TourRepository tourRepositoryForReservation;

    @Mock
    private UserRepository userRepositoryForReservation;

    @Test
    void testCreateReservation_Success() throws TourNotFoundException {
        
        CreateReservationRequest request = new CreateReservationRequest(1L, 3);
        
        Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Reservation reservation = new Reservation(1L, user, tour, 3, 300000.0, 
                LocalDate.of(2026, 6, 10), Status.CONFIRMED);
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testuser");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReservation.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(tourRepositoryForReservation.findById(1L)).thenReturn(Optional.of(tour));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(reservation);

        ReservationResponse result = (ReservationResponse) reservationService.addReservation(request).getBody();

        assertEquals(3, result.getNumberOfPersons());
        assertEquals(Status.CONFIRMED, result.getStatus());
        verify(reservationRepository, times(1)).save(any(Reservation.class));
    }

    @Test
    void testCreateReservation_TourNotFound() {
        
        CreateReservationRequest request = new CreateReservationRequest(99L, 3);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReservation.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(tourRepositoryForReservation.findById(99L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(TourNotFoundException.class, () -> {
            reservationService.addReservation(request);
        });

        assertTrue(exception.getMessage().contains("Tour not found"));
    }

    @Test
    void testCreateReservation_ExceedsSlots() {
        
        CreateReservationRequest request = new CreateReservationRequest(1L, 25);
        Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReservation.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(tourRepositoryForReservation.findById(1L)).thenReturn(Optional.of(tour));

        Exception exception = assertThrows(RuntimeException.class, () -> {
            reservationService.addReservation(request);
        });

        assertTrue(exception.getMessage().contains("Not enough available slots"));
    }

    @Test
    void testGetReservationById_Success() throws ReservationNotFoundException {
        
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Reservation reservation = new Reservation(1L, user, tour, 2, 300000.0, 
                LocalDate.of(2026, 6, 10), Status.CONFIRMED);
        
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));

        ReservationResponse result = (ReservationResponse) reservationService.getById(1L).getBody();

        assertEquals(2, result.getNumberOfPersons());
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllReservations_Success() {
       
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Reservation res1 = new Reservation(1L, user, tour, 3, 300000.0, 
                LocalDate.of(2026, 6, 10), Status.CONFIRMED);
        Reservation res2 = new Reservation(1L, user, tour, 4, 400000.0, 
                LocalDate.of(2026, 6, 11), Status.CONFIRMED);
                
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReservation.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(reservationRepository.findAllByUserId(1L)).thenReturn(Arrays.asList(res1, res2));

        List<ReservationResponse> result = (List<ReservationResponse>) reservationService.getAll().getBody();

        assertEquals(2, result.size());
    }

    @Test
    void testUpdateReservation_Success() throws ReservationNotFoundException {
        
        UpdateReservationRequest request = new UpdateReservationRequest(1L, 4);
        Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Reservation reservation = new Reservation(1L, user, tour, 2, 300000.0, 
                LocalDate.of(2026, 6, 10), Status.CONFIRMED);
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReservation.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(tourRepositoryForReservation.findById(1L)).thenReturn(Optional.of(tour));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(reservation);

        ReservationResponse result = (ReservationResponse) reservationService.updateReservation(request).getBody();

        assertNotNull(result);
        verify(reservationRepository, times(1)).save(any(Reservation.class));
    }

    @Test
    void testCancelReservation_Success() throws ReservationNotFoundException {
       
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Reservation reservation = new Reservation(1L, user, tour, 2, 300000.0, 
                LocalDate.of(2026, 6, 10), Status.CONFIRMED);
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReservation.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(any(Reservation.class))).thenReturn(reservation);

        reservationService.cancelReservation(1L);

        verify(reservationRepository, times(1)).save(any(Reservation.class));
    }


}
