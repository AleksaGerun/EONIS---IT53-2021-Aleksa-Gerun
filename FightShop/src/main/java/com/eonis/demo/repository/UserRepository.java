package com.eonis.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eonis.demo.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel, Integer>{

	public UserModel findById(int id);
	
	public UserModel findByUsername(String username);
	
	public UserModel findByEmail(String email);
}
