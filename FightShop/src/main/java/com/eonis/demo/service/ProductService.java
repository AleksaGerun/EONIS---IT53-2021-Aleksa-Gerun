package com.eonis.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.eonis.demo.exceptions.InvalidInputException;
import com.eonis.demo.exceptions.ResourceNotFoundException;
import com.eonis.demo.model.ProductModel;
import com.eonis.demo.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired	
	private ProductRepository repository;

	public List<ProductModel> getAllProducts() {
		return repository.findAll();
	}
	
	public ProductModel getProductById(int id) {	
		ProductModel product = repository.findById(id);
		
		if(product == null) {
			throw new ResourceNotFoundException("Product with ID: " + id + " doesn't exist!");
		}
		
		return product;
	}
	
	public ProductModel createProduct(ProductModel product) {
		if(product.getPrice() < 0) {
			throw new InvalidInputException("Price cannot be less than 0!");
		}else if(product.getStockQuantity() < 0) {
			throw new InvalidInputException("Quantity cannot be less than 0!");
		}
		return repository.save(product);
	}
	
	public ProductModel updateProduct(int id, ProductModel newProductInfo) {
		ProductModel product = getProductById(id);
		
		if(newProductInfo.getPrice() < 0) {
			throw new InvalidInputException("Price cannot be less than 0!");
		}else if(newProductInfo.getStockQuantity() < 0) {
			throw new InvalidInputException("Quantity cannot be less than 0!");
		}
		
		product.setCategory(newProductInfo.getCategory());
		product.setDescription(newProductInfo.getDescription());
		product.setImageUrl(newProductInfo.getImageUrl());
		product.setName(newProductInfo.getName());
		product.setPrice(newProductInfo.getPrice());
		product.setStockQuantity(newProductInfo.getStockQuantity());
		product.setSize(newProductInfo.getSize());
		product.setWeight(newProductInfo.getWeight());
		
		return repository.save(product);
	}
	
	public void deleteProduct(int id) {
		ProductModel product = getProductById(id);
		
		repository.delete(product);
	}
	
	public Page<ProductModel> getProducts(String search, Pageable pageable) {
	    if (search != null && !search.trim().isEmpty()) {
	        return repository.findByNameContainingIgnoreCase(search, pageable);
	    }
	    return repository.findAll(pageable);
	}
}
