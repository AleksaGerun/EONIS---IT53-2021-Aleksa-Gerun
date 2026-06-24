package com.eonis.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eonis.demo.model.UserModel;
import com.eonis.demo.repository.UserRepository;
import com.eonis.demo.security.JwtUtils;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtUtils utils;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginRequest) {
		try {
			String username = loginRequest.get("username");
			String password = loginRequest.get("password");
			
			Authentication authentication = authManager.authenticate(
					new UsernamePasswordAuthenticationToken(username, password));
			
			SecurityContextHolder.getContext().setAuthentication(authentication);
			
			String jwt = utils.generateToken(username);
			UserModel user = userRepository.findByUsername(username);

			return ResponseEntity.status(HttpStatus.OK).body(Map.of("token", jwt, "username", username, "role", user.getRole()));
			
		} catch (org.springframework.security.core.AuthenticationException ex) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(Map.of("error", "Unauthorized", "message", "Invalid username or password!"));
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Map.of("error", "Internal Server Error", "message", ex.getMessage()));
		}
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody UserModel signUpRequest){
		if(userRepository.findByUsername(signUpRequest.getUsername()) != null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Korisnik sa tim korisničkim imenom već postoji!"));
		}
		if(userRepository.findByEmail(signUpRequest.getEmail()) != null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Korisnik sa tom email adresom već postoji!"));
		}
		
		UserModel newUser = new UserModel();
		newUser.setUsername(signUpRequest.getUsername());
		newUser.setEmail(signUpRequest.getEmail());
		newUser.setPassword(encoder.encode(signUpRequest.getPassword()));
		newUser.setRole("USER");
		
		userRepository.save(newUser);

		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "User was successfully created!"));
	}
}
