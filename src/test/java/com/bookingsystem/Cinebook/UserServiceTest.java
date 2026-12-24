
package com.bookingsystem.Cinebook;

import com.bookingsystem.Cinebook.dto.RegisterRequest;
import com.bookingsystem.Cinebook.dto.UserResponse;
import com.bookingsystem.Cinebook.model.User;
import com.bookingsystem.Cinebook.repository.UserRepository;

import com.bookingsystem.Cinebook.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldRegisterUserSuccessfully() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Biswas");
        request.setEmail("biswas@gmail.com");
        request.setPassword("password123");

        when(userRepository.existsByEmail("biswas@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encrypted_password");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> {
                    User user = invocation.getArgument(0);
                    user.setId(1L);
                    return user;
                });
        UserResponse response = userService.addUser(request);
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Biswas", response.getName());
        assertEquals("biswas@gmail.com", response.getEmail());
        assertEquals("USER", response.getRole());
        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(any(User.class));
    }
}
