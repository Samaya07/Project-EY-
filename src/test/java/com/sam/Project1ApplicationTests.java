package com.sam;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sam.config.CurrentUserUtil;
import com.sam.dto.request.ChangePassRequest;
import com.sam.dto.request.SignupUserRequest;
import com.sam.dto.request.UpdateUserRequest;
import com.sam.dto.response.UserResponse;
import com.sam.enums.Role;
import com.sam.mapper.UserMapper;
import com.sam.model.User;
import com.sam.repository.UserRepository;
import com.sam.service.UserServiceImpl;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class Project1ApplicationTests {

    @InjectMocks
    private UserServiceImpl authService;

    @Mock private UserRepository userRepository;
    @Mock private CurrentUserUtil currentUserUtil;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private UserMapper userMapper;

    @Test
    void testUserRegisterationSuccess() {
    	
    	    SignupUserRequest request = new SignupUserRequest("testusername", "test@gmail.com", "test user",
    	            "9438474765", "Password@123", "Password@123", Role.ROLE_USER);
    	    
    	    User user = new User();
    	    user.setEmail("test@gmail.com");
    	    user.setUsername("testusername");

    	    when(userMapper.createRequestToUser(any(SignupUserRequest.class))).thenReturn(user);

    	    when(passwordEncoder.encode(anyString())).thenReturn("encodedPass");
    	    when(userRepository.save(any(User.class))).thenReturn(user);
    	    
    	    UserResponse mockResponse = new UserResponse();
    	    mockResponse.setUsername("testusername");
    	    when(userMapper.toResponse(any(User.class))).thenReturn(mockResponse);

    	    ResponseEntity<?> response = authService.addUser(request);
    	    
    	    assertTrue(response.getBody() instanceof UserResponse, "Expected UserResponse but got: " + response.getBody());
    	

        
    }


    @Test
    void testUpdateProfile_Success() {
        UpdateUserRequest request = new UpdateUserRequest("Updated Name");
        User user = new User(1L, "testusername", "test@gmail.com", "test user", "9876543210", "pass");
        
        UserResponse mockResponse = new UserResponse();
        mockResponse.setFullName("Updated Name");
        
        when(userMapper.updateRequestToUser(any(), any(), anyLong())).thenReturn(user);
        when(currentUserUtil.getUser()).thenReturn(user); 
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(userMapper.toResponse(any(User.class))).thenReturn(mockResponse);

        ResponseEntity<?> response = authService.updateUser(request);
        
        assertNotNull(response.getBody(), "Service returned an empty response body");
        UserResponse result = (UserResponse) response.getBody();

        assertEquals("Updated Name", result.getFullName());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testChangePassword_Success() {
        ChangePassRequest request = new ChangePassRequest("OldPass@123", "NewPass@123");
        User user = new User(1L, "testusername", "test@gmail.com", "test user", "9876543210", "encodedOldPass");
        
        when(currentUserUtil.getUser()).thenReturn(user); 
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedNewPass");
        when(userRepository.save(any(User.class))).thenReturn(user);

        String result = (String) authService.changePass(request).getBody();

        assertEquals("The password has been updated", result);
        verify(passwordEncoder).matches(anyString(), anyString());
        verify(userRepository).save(any(User.class));
    }
}
