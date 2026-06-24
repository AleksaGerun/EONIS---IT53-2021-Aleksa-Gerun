package com.eonis.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eonis.demo.dto.UserDTO;
import com.eonis.demo.mapper.UserMapper;
import com.eonis.demo.model.UserModel;
import com.eonis.demo.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

	@Autowired
	private UserService service;

	@GetMapping
	public ResponseEntity<?> getUsers(){
		return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDTOList(service.getUsers()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(@PathVariable int id){
		return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDTO(service.getUserById(id)));
	}

	@GetMapping("/username/{username}")
	public ResponseEntity<UserDTO> getUserByUsername(@PathVariable String username) {
		return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDTO(service.getUserByUsername(username)));
	}

	@GetMapping("/email/{email}")
	public ResponseEntity<UserDTO> getUserByEmail(@PathVariable String email) {
		return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDTO(service.getUserByEmail(email)));
	}

	@PostMapping("/register")
	public ResponseEntity<?> createUser(@RequestBody UserModel user) {
		return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toDTO(service.createUser(user)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody UserModel user) {
		return ResponseEntity.status(HttpStatus.OK).body(UserMapper.toDTO(service.updateUser(id, user)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable int id) {
		service.deleteUser(id);
		return ResponseEntity.status(HttpStatus.OK).body("User with ID: " + id + " was deleted!");
	}
}
