
package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.dto.RegisterRequest;
import com.bookingsystem.Cinebook.dto.UserResponse;
import com.bookingsystem.Cinebook.model.User;
import com.bookingsystem.Cinebook.service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserService userService;

    // Registration
    @PostMapping("/register")
    public UserResponse register(
            @Valid @RequestBody RegisterRequest request) {

        return userService.addUser(request);
    }

    @GetMapping("/test")
    public String getIt() {
        return "Hello Bishu Thapa";
    }

    @GetMapping("/getAllUsers")
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/byPageNo")
    public Page<User> getUserByPages(
            @RequestParam int pageNo,
            @RequestParam int size) {

        return userService.getUserByPage(pageNo, size);
    }

    @GetMapping("/getById/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @DeleteMapping("/deleteById/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @PutMapping("/update/{id}")
    public void updateUser(
            @RequestBody User user,
            @PathVariable Long id) {

        userService.updateUser(user, id);
    }
}
