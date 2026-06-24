package com.eonis.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eonis.demo.mapper.OrderMapper;
import com.eonis.demo.model.OrderModel;
import com.eonis.demo.service.OrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

	@Autowired
	OrderService service;

	@GetMapping
	public ResponseEntity<?> getAllOrders(){
		return ResponseEntity.status(HttpStatus.OK).body(OrderMapper.toDTOList(service.getAllOrders()));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getOrderById(@PathVariable("id") int orderId) {
		return ResponseEntity.status(HttpStatus.OK).body(OrderMapper.toDTO(service.getOrderById(orderId)));
	}

	@GetMapping("/my-orders")
	public ResponseEntity<?> getOrderByUserId(Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.status(HttpStatus.OK).body(OrderMapper.toDTOList(service.getOrdersByUsername(username)));
	}
	/*
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody OrderModel order, Authentication authentication){
		String username = authentication.getName();
		return ResponseEntity.status(HttpStatus.CREATED).body(service.createOrder(order, username));
	}
	*/
	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody OrderModel order, Authentication authentication) {
		String username = authentication.getName();
		return ResponseEntity.status(HttpStatus.CREATED).body(OrderMapper.toDTO(service.createOrder(order, username)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateOrderStatus(@PathVariable int id, @RequestBody OrderModel newOrderInfo) {
		return ResponseEntity.status(HttpStatus.OK).body(OrderMapper.toDTO(service.updateOrder(id, newOrderInfo)));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteOrder(@PathVariable int id) {
		service.deleteOrder(id);
		return ResponseEntity.status(HttpStatus.OK).build();
	}
}
