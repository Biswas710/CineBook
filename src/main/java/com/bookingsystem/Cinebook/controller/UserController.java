package com.bookingsystem.Cinebook.controller;

import com.bookingsystem.Cinebook.dto.UserRequestDto;
import com.bookingsystem.Cinebook.model.User;
import com.bookingsystem.Cinebook.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    Logger logger= LoggerFactory.getLogger(UserController.class);
    @PostMapping("/addUser")


    String addUser(@Valid @RequestBody UserRequestDto user){

        userService.addUser(user);
        return "Created";
    }
    @GetMapping("/test")
    String getIt(){
        return "Hello Bishu Thapa";
    }
    @GetMapping("/getAllUsers")
    List<User>getAll(){

        return userService.getAll();
    }
    @GetMapping("/byPageNo")
    Page<User> getUserByPages(@RequestParam int pageNo,@RequestParam int size){
        return userService.getUserByPage(pageNo,size);

    }
    @GetMapping("/getById/{id}")
    User getAll(@PathVariable Long id){
        return userService.getById(id);
    }
    @DeleteMapping("/deleteById/{id}")
    void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }
    @PutMapping("/update/{id}")
    void updateUser(@RequestBody User user,@PathVariable Long id){
        userService.updateUser(user,id);
    }
}
