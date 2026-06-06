package com.thiha.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.thiha.dto.UserRequest;
import com.thiha.dto.UserResponse;
import com.thiha.entity.AppUser;
import com.thiha.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepo;
	private final PasswordEncoder encoder;
	
	public UserResponse createUser(UserRequest request) {
		AppUser user = new AppUser();
		
		user.setUsername(request.username());
		user.setPassword(encoder.encode(request.password()));
		
		AppUser saved = userRepo.save(user);
		
		return mapToResponse(saved);
	}
	
	public List<UserResponse> getAllUsers(){
		return userRepo.findAll()
				.stream()
				.map(this::mapToResponse)
				.toList();
	}

	public UserResponse getUserById(Long id) {
		AppUser user = userRepo.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
		return mapToResponse(user);
	}
	
	public UserResponse updateUser(Long id, UserRequest request) {
		AppUser user = userRepo.findById(id).orElseThrow(() -> new RuntimeException());
		
		user.setUsername(request.username());
		user.setPassword(encoder.encode(request.password()));
		
		AppUser updated = userRepo.save(user);
		return mapToResponse(updated);
	}
	
	public boolean deleteUser(Long id) {
		boolean isDelete = false;
		if(!userRepo.existsById(id)) {
			isDelete = false;
			throw new RuntimeException("User not found");
		}
		isDelete = true;
		userRepo.deleteById(id);
		return isDelete;
	}
	
	private UserResponse mapToResponse(AppUser user) {
		return new UserResponse(user.getId(),user.getUsername(),user.getPassword());
	}
}
