package com.eonis.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.eonis.demo.exceptions.InvalidInputException;
import com.eonis.demo.exceptions.ResourceNotFoundException;
import com.eonis.demo.model.UserModel;
import com.eonis.demo.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public List<UserModel> getUsers(){
		return repository.findAll();
	}
	
	public UserModel getUserById(int id) {
		UserModel user = repository.findById(id);
		
		if(user == null) {
			throw new ResourceNotFoundException("User with ID: " + id + " does not exist!");
		}
		return user;
	}
	
	public UserModel getUserByUsername(String username) {
		UserModel user = repository.findByUsername(username);
		
		if(user == null) {
			throw new ResourceNotFoundException("User with username: " + username + " does not exist!");
		}
		return user;
	}
	
	public UserModel getUserByEmail(String email) {
		UserModel user = repository.findByEmail(email);
		
		if(user == null) {
			throw new ResourceNotFoundException("User with email: " + email + " does not exist!");
		}
		return user;
	}
	
	public UserModel createUser(UserModel user) {
		if(repository.findByUsername(user.getUsername()) != null) {
			throw new InvalidInputException("Username is taken!");
		}else if (repository.findByEmail(user.getEmail()) != null) {
			throw new InvalidInputException("Email is already in use!");
		}

		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("USER");
		return repository.save(user);
	}

	public UserModel updateUser(int id, UserModel newUserInfo) {
		UserModel user = getUserById(id);

		UserModel existingByUsername = repository.findByUsername(newUserInfo.getUsername());
		if (existingByUsername != null && existingByUsername.getId() != id) {
			throw new InvalidInputException("Username is taken!");
		}

		UserModel existingByEmail = repository.findByEmail(newUserInfo.getEmail());
		if (existingByEmail != null && existingByEmail.getId() != id) {
			throw new InvalidInputException("Email is already in use!");
		}

		if (newUserInfo.getEmail() != null) user.setEmail(newUserInfo.getEmail());
		if (newUserInfo.getPassword() != null) user.setPassword(passwordEncoder.encode(newUserInfo.getPassword()));
		if (newUserInfo.getRole() != null) user.setRole(newUserInfo.getRole());
		if (newUserInfo.getUsername() != null) user.setUsername(newUserInfo.getUsername());

		return repository.save(user);
	}
	
	public void deleteUser(int id) {
		UserModel user = getUserById(id);
		
		repository.delete(user);
	}
}
