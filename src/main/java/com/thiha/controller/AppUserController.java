package com.thiha.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.thiha.dto.AuthResponse;
import com.thiha.dto.LoginRequest;
import com.thiha.service.JwtService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class AppUserController {

	@Autowired
	JwtService jwtService;
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request,
			HttpServletResponse response){
		if(!"admin".equals(request.getUsername()) && !"123".equals(request.getPassword())) {
			return ResponseEntity.status(401).build();
		}
		
		String accessToken = jwtService.generateAccessToken(request.getUsername());
		String refreshToken = jwtService.generateRefreshToken(request.getUsername());
				
		Cookie cookie = new Cookie("refreshToken", refreshToken);
		cookie.setHttpOnly(true);
		cookie.setSecure(false);
		cookie.setPath("/");
		cookie.setMaxAge(7*24*60*60);
		
		response.addCookie(cookie);
		
		return ResponseEntity.ok(new AuthResponse(accessToken));
	}
	
	@PostMapping("/refresh")
	public ResponseEntity<AuthResponse> refresh(@CookieValue("refreshToken") String refreshToken){
		
		try {
			String username = jwtService.extractUsername(refreshToken);
			
			String newAccessToken = jwtService.generateAccessToken(username);
			
			return ResponseEntity.ok(new AuthResponse(newAccessToken));
		} catch(Exception e) {
			return ResponseEntity.status(401).build();
		}
	}
	
	@GetMapping("/profile")
	public String profile(Authentication authentication) {
		return "Welcome " + authentication.getName();
	}
	
	public String save() {
		
		return null;
	}
}
