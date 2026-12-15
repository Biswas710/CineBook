package com.bookingsystem.Cinebook.service;

import com.bookingsystem.Cinebook.exception.NotFoundException;
import com.bookingsystem.Cinebook.dto.UserRequestDto;
import com.bookingsystem.Cinebook.model.User;
import com.bookingsystem.Cinebook.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public void addUser(UserRequestDto user) {
        User userToSave=new User();
        userToSave.setName(user.getName());
        userToSave.setEmail(user.getEmail());
        userToSave.setPassword(user.getPassword());
        userToSave.setRole("USER");
        System.out.println("Name: " + userToSave.getName());
        System.out.println("Email: " + userToSave.getEmail());
        System.out.println("Password: " + userToSave.getPassword());
        System.out.println("Role: " + userToSave.getRole());

        userRepository.save(userToSave);

    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new NotFoundException("User with id "+id+" not found"));
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public void updateUser(User user,Long id) {
        User user1=userRepository.findById(id).orElseThrow();
        user1.setName(user.getName());
        user1.setEmail(user.getName());
        user1.setPassword(user.getPassword());
        user1.setRole(user.getRole());
        userRepository.save(user1);

    }

    public Page<User> getUserByPage(int pageNo, int size) {
        Pageable pageable = PageRequest.of(pageNo, size);
        return userRepository.findAll(pageable);
    }
}
