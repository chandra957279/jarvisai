package com.jarvis.jarvisai.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.dto.UserRequest;
import com.jarvis.jarvisai.dto.UserResponse;
import com.jarvis.jarvisai.entity.User;
import com.jarvis.jarvisai.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository , PasswordEncoder passwordEncoder) {
		
		this.userRepository =userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public UserResponse saveUser(UserRequest request) {
		
		User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Default Role
        user.setRole("USER");

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
	}
	
	public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()))
                .collect(Collectors.toList());
    }
}
