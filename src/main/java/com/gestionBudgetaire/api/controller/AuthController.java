package com.gestionBudgetaire.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.gestionBudgetaire.api.DTO.AuthRequest;
import com.gestionBudgetaire.api.DTO.AuthResponse;
import com.gestionBudgetaire.api.model.User;
import com.gestionBudgetaire.api.repository.UserRepository;
import com.gestionBudgetaire.api.security.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final PasswordEncoder passwordEncoder;
	private final UserRepository userRepository;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	
	AuthController(PasswordEncoder passwordEncoder, UserRepository userRepository, 
			AuthenticationManager authenticationManager, JwtService jwtService){
		this.passwordEncoder = passwordEncoder;
		this.userRepository = userRepository;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}
	
	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public void register(@RequestBody AuthRequest request) {
		User user = new User();
		user.setUsername(request.username());
		user.setPassword(passwordEncoder.encode(request.password()));
		userRepository.save(user);
	}
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest request) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.username(), request.password()));
		return new AuthResponse(jwtService.generateToken(request.username()));
	}

}
