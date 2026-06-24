package com.eonis.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eonis.demo.dto.ProductDTO;
import com.eonis.demo.mapper.ProductMapper;
import com.eonis.demo.model.ProductModel;
import com.eonis.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

	@Autowired
	private ProductService service;

	/*
	@GetMapping
	public List<ProductModel> getProducts(){
		return service.getAllProducts();
	}
	*/

	@GetMapping("/{id}")
	public ProductDTO getProductById(@PathVariable int id){
		return ProductMapper.toDTO(service.getProductById(id));
	}

	@PostMapping
	public ResponseEntity<?> createProduct(@RequestBody ProductModel product){
		return ResponseEntity.status(HttpStatus.CREATED).body(ProductMapper.toDTO(service.createProduct(product)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestBody ProductModel product){
		return ResponseEntity.status(HttpStatus.OK).body(ProductMapper.toDTO(service.updateProduct(id, product)));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable int id){
		service.deleteProduct(id);
		return ResponseEntity.status(HttpStatus.OK).body("Product with ID: " + id + " was deleted!");
	}
	
	@GetMapping
	public ResponseEntity<?> getProducts(
	        @RequestParam(required = false) String search,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "id,asc") String[] sort) {
	    
	    String sortField = sort[0];
	    Sort.Direction direction = sort.length > 1 && sort[1].equalsIgnoreCase("desc") 
	            ? Sort.Direction.DESC : Sort.Direction.ASC;
	    
	    Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortField));

	    Page<ProductModel> productPage = service.getProducts(search, pageable);

	    return ResponseEntity.status(HttpStatus.OK).body(productPage.map(ProductMapper::toDTO));
	}
}
