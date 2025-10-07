package com.example.demo.service;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.Timer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import io.micrometer.prometheus.PrometheusConfig;
import io.micrometer.prometheus.PrometheusMeterRegistry;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldReturnUserName_whenUserExists() {
    	PrometheusMeterRegistry registry = new PrometheusMeterRegistry(PrometheusConfig.DEFAULT);
        Timer timer = (Timer) registry.timer("application.process.time");  
        ((io.micrometer.core.instrument.Timer) timer).record(()->{
			User user = new User(1L, "Alice");
	        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

	        String result = userService.getUserNameById(1L);

	        assertEquals("Alice", result);
	        verify(userRepository).findById(1L);
		});
        
       // System.out.println(registry.scrape());

       
    }
    @Test
    void shouldReturnUnknown_whenUserNotFound() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());
        
        String result = userService.getUserNameById(2L);
        
        assertEquals("Unknown", result);
    }
}