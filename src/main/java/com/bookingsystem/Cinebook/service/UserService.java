
package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.dto.RegisterRequest;
import com.bookingsystem.Cinebook.dto.UserResponse;
import com.bookingsystem.Cinebook.exception.NotFoundException;
import com.bookingsystem.Cinebook.model.User;
import com.bookingsystem.Cinebook.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public UserResponse addUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered"
            );
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // Hash the password before saving
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );


        user.setRole("USER");

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "User with id " + id + " not found"
                        )
                );
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public Page<User> getUserByPage(int pageNo, int size) {
        Pageable pageable = PageRequest.of(pageNo, size);
        return userRepository.findAll(pageable);
    }

    public void updateUser(User user, Long id) {
        User existingUser = getById(id);

        existingUser.setName(user.getName());
        existingUser.setEmail(user.getEmail());

        userRepository.save(existingUser);
    }
}
