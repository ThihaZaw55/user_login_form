package com.thiha.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.thiha.dto.UserRequest;
import com.thiha.dto.UserResponse;
import com.thiha.entity.AppUser;
import com.thiha.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/api/users")
@CrossOrigin("*")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	
	@PostMapping
	public UserResponse createUser(@RequestBody UserRequest request) {
		return userService.createUser(request);
	}
	
	@GetMapping
	public List<UserResponse> getAllUser(){
		return userService.getAllUsers();
	}
	
	@GetMapping("/{id}")
	public UserResponse getUserById(@PathVariable Long id) {
		
		return userService.getUserById(id);
	}

	@PutMapping("/{id}")
	public UserResponse updateUser(Long id, UserRequest request) {
		return userService.updateUser(id, request);
	}
}
