package com.thiha.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.thiha.entity.AppUser;
import com.thiha.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository userRepo;
	private final PasswordEncoder passwordEncoder;
	
	public AppUser login(String username, String password) {
		
		AppUser user = userRepo.findByUsername(username).orElse(null);
		
		if(user == null) {
			return null;
		}
		
		if(!passwordEncoder.matches(password, user.getPassword())) {
			return null;
		}
		return user;
	}
}
