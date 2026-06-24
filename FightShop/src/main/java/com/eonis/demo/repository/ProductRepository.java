package com.eonis.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.eonis.demo.model.ProductModel;

public interface ProductRepository extends JpaRepository<ProductModel, Integer>{
	
	ProductModel findById(int id);
	Page<ProductModel> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
