package com.jarvis.jarvisai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jarvis.jarvisai.dto.UserRequest;
import com.jarvis.jarvisai.dto.UserResponse;
import com.jarvis.jarvisai.entity.User;
import com.jarvis.jarvisai.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	
	private final UserService userService;
	
	public UserController(UserService userService) {
        this.userService = userService;
    }

	
	@PostMapping
	public UserResponse createUser(@Valid @RequestBody UserRequest request) {
		return userService.saveUser(request 	);
	}
	
	@GetMapping
	public List<UserResponse> getAllUsers(){
		return userService.getAllUsers();
	}
	@GetMapping("/profile")
	public String profile() {
	    return "Welcome to Jarvis AI. JWT Authentication Successful!";
	}
	
}
