package com.cognizant.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private UserService userService;
    
    @Test
    void testGetUserInfoSuccess() {
        when(userRepository.findNameById(1)).thenReturn("Alice");
        
        String result = userService.getUserInfo(1);
        
        assertEquals("User: Alice", result);
        verify(userRepository, times(1)).findNameById(1);
    }
    
    @Test
    void testGetUserInfoNotFound() {
        when(userRepository.findNameById(2)).thenReturn(null);
        
        String result = userService.getUserInfo(2);
        
        assertEquals("Unknown User", result);
        verify(userRepository, times(1)).findNameById(2);
    }
}
