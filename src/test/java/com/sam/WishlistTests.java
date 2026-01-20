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

import com.sam.dto.request.AddWishlistRequest;
import com.sam.dto.response.WishlistResponse;
import com.sam.enums.Status;
import com.sam.model.Tour;
import com.sam.model.User;
import com.sam.model.Wishlist;
import com.sam.repository.TourRepository;
import com.sam.repository.UserRepository;
import com.sam.repository.WishlistRepository;
import com.sam.service.WishlistService;

@ExtendWith(MockitoExtension.class)
class WishlistTests {

	 // Wishlist test cases

    @InjectMocks
    private WishlistService wishlistService;

    @Mock
    private WishlistRepository wishlistRepository;

    @Mock
    private TourRepository tourRepositoryForWishlist;

    @Mock
    private UserRepository userRepositoryForWishlist;

    @Test
    void testAddToWishlist_Success() {
        // TC-WISH-001
        AddWishlistRequest request = new AddWishlistRequest(1L);
        Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
        
        Wishlist wishlist = new Wishlist(1L, user, tour);
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForWishlist.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(tourRepositoryForWishlist.findById(1L)).thenReturn(Optional.of(tour));
        when(wishlistRepository.save(any(Wishlist.class))).thenReturn(wishlist);

        WishlistResponse result = (WishlistResponse) wishlistService.addToWishlist(request).getBody();

        assertEquals(1L, result.getTourId());
        verify(wishlistRepository, times(1)).save(any(Wishlist.class));
    }

    @Test
    void testGetAllWishlist_Success() {
        
    	User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
    	Tour tour1 = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
    	Tour tour2 = new Tour(2L, "Paris Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,10), LocalDate.of(2026, 6, 30), 20, 20, 20, Status.ACTIVE);
        Wishlist wish1 = new Wishlist(1L, user, tour1);
        Wishlist wish2 = new Wishlist(2L, user, tour2);
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForWishlist.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(wishlistRepository.findAllByUserId(1L)).thenReturn(Arrays.asList(wish1, wish2));

        List<WishlistResponse> result = (List<WishlistResponse>) wishlistService.getAll().getBody();

        assertEquals(2, result.size());
    }

    @Test
    void testRemoveFromWishlist_Success() {
        
    	User user = new User(1L, "testusername", "test@gmail.com", "test user", 
                "9876543210", "Password@123");
    	Tour tour = new Tour(1L, "Swiss Adventure", "Amazing tour for 20 days in the alps", "Switzerland",
                50000.0, LocalDate.of(2026,6,15), LocalDate.of(2026, 6, 30), 15, 20, 20, Status.ACTIVE);
        Wishlist wishlist = new Wishlist(1L, user, tour);
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn("testusername");
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(securityContext);
        
        when(userRepositoryForWishlist.findByUsername("testusername")).thenReturn(Optional.of(user));
        when(wishlistRepository.findById(1L)).thenReturn(Optional.of(wishlist));
        doNothing().when(wishlistRepository).deleteById(1L);

        wishlistService.removeTour(1L);

        verify(wishlistRepository, times(1)).deleteById(1L);
    }

}
