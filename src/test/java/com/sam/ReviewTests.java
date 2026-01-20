package com.sam;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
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

import com.sam.dto.request.CreateReviewRequest;
import com.sam.dto.request.UpdateReviewRequest;
import com.sam.dto.response.ReviewResponse;
import com.sam.enums.Status;
import com.sam.exception.ReviewNotFoundException;
import com.sam.exception.TourNotFoundException;
import com.sam.model.Review;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.repository.ReviewRepository;
import com.sam.repository.TourRepository;
import com.sam.repository.UserRepository;
import com.sam.service.ReviewService;

@ExtendWith(MockitoExtension.class)
class ReviewTests {

	 //Review tests

    @InjectMocks
    private ReviewService reviewService;

    @Mock
    private ReviewRepository reviewRepository;

    @Mock
    private TourRepository tourRepositoryForReview;

    @Mock
    private UserRepository userRepositoryForReview;

    @Test
    void testAddReview_Success() throws TourNotFoundException {
       
        CreateReviewRequest request = new CreateReviewRequest(1L, 9, "Amazing!");
        
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        Review review = new Review(1L, user, tour, 9, "Amazing!", LocalDate.of(2026, 7, 1));
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReview.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(tourRepositoryForReview.findById(1L)).thenReturn(Optional.of(tour));
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        ReviewResponse result = (ReviewResponse) reviewService.addReview(request).getBody();

        assertEquals(9, result.getRating());
        assertEquals("Amazing!", result.getComment());
        verify(reviewRepository, times(1)).save(any(Review.class));
    }

    @Test
    void testAddReview_InvalidRating() {
       
        CreateReviewRequest request = new CreateReviewRequest(1L, 15, "Invalid");

        Exception exception = assertThrows(RuntimeException.class, () -> {
            reviewService.addReview(request);
        });

        assertTrue(exception.getMessage().contains("The maximum rating possible is"));
    }

    @Test
    void testGetAllReviews_Success() {
        
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
    	Tour tour1 = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
    	Tour tour2 = new Tour(2L, "Paris Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,10), LocalDate.of(2026, 6, 30), 20, 20, 20, Status.ACTIVE);
    	
    	Review rev1 = new Review(1L, user, tour1, 8, "Good", LocalDate.of(2026, 7, 1));
        Review rev2 = new Review(2L, user, tour2, 7, "Nice", LocalDate.of(2026, 8, 1));
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReview.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(reviewRepository.findByUserId(1L)).thenReturn(Arrays.asList(rev1, rev2));

        List<ReviewResponse> result = (List<ReviewResponse>) reviewService.getAll().getBody();

        assertEquals(2, result.size());
    }

    @Test
    void testUpdateReview_Success() throws ReviewNotFoundException {
        
        UpdateReviewRequest request = new UpdateReviewRequest(1L, 1L, 9);
        
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Review review = new Review(1L, user, tour, 8, "Good", LocalDate.of(2026, 7, 1));
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReview.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(reviewRepository.findById(1L)).thenReturn(Optional.of(review));
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        ReviewResponse result = (ReviewResponse) reviewService.updateReview(request).getBody();

        assertNotNull(result);
        verify(reviewRepository, times(1)).save(any(Review.class));
    }

    @Test
    void testDeleteReview_Success() throws ReviewNotFoundException {
    	
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
    	User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        Review review = new Review(1L, user, tour, 8, "Good", LocalDate.of(2026, 7, 1));
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForReview.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(reviewRepository.findById(1L)).thenReturn(Optional.of(review));
        doNothing().when(reviewRepository).deleteById(1L);

        reviewService.deleteReview(1L);

        verify(reviewRepository, times(1)).deleteById(1L);
    }

}
