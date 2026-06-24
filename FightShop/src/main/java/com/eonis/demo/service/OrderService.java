package com.eonis.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eonis.demo.exceptions.InvalidInputException;
import com.eonis.demo.exceptions.ResourceNotFoundException;
import com.eonis.demo.model.OrderItemModel;
import com.eonis.demo.model.OrderModel;
import com.eonis.demo.model.ProductModel;
import com.eonis.demo.model.UserModel;
import com.eonis.demo.repository.OrderRepository;
import com.eonis.demo.repository.ProductRepository;
import com.eonis.demo.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired 
	private UserRepository userRepository;
	
	public List<OrderModel> getAllOrders(){
		return orderRepository.findAll();
	}
	
	public OrderModel getOrderById(int orderId) {
		OrderModel order = orderRepository.findById(orderId);
		if(order == null) {
			throw new ResourceNotFoundException("Order with ID: " + orderId + " not found!");
		}
		return order;
	}
	
	public List<OrderModel> getOrdersByUserId(int userId){
		return orderRepository.findByUserId(userId);
	}
	
	public List<OrderModel> getOrdersByUsername(String username){
		UserModel user = userRepository.findByUsername(username);
		return orderRepository.findByUserId(user.getId());
	}
	
	@Transactional
	public OrderModel createOrder(OrderModel order, String username) {
		UserModel user = userRepository.findByUsername(username);
		if(user == null) {
			throw new ResourceNotFoundException("User with that username does not exist!");
		}
		
		order.setUser(user);
		order.setOrderDate(LocalDateTime.now());
		order.setStatus("PENDING");
		
		double totalPrice = 0;
		
		for(OrderItemModel item : order.getOrderList()) {
			ProductModel product = productRepository.findById(item.getProduct().getId());
			if(product == null) {
				throw new ResourceNotFoundException("Order item with ID: " + item.getProduct().getId() + " does not exist!");
			}
			if(product.getStockQuantity() < item.getQuantity()) {
				throw new InvalidInputException("Not enough items in stock for product: " + product.getName() +
						" Available: " + product.getStockQuantity());
			}
			
			product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
			productRepository.save(product);
			
			item.setPrice(product.getPrice());
			item.setOrder(order);
			totalPrice += item.getPrice() * item.getQuantity();
		}
		
		order.setTotalPrice(totalPrice);
		
		return orderRepository.save(order);
	}
	
	@Transactional
	public OrderModel updateOrder(int id, OrderModel newOrderInfo) {
		OrderModel order = orderRepository.findById(id);
		if(order == null) {
			throw new ResourceNotFoundException("Order with ID: " + id + " not found!");
		}

		if(newOrderInfo.getOrderDate() != null) {
			order.setOrderDate(newOrderInfo.getOrderDate());
		}
		if(newOrderInfo.getStatus() != null) {
			order.setStatus(newOrderInfo.getStatus());
		}
		if(newOrderInfo.getOrderList() != null) {
			order.setOrderList(newOrderInfo.getOrderList());
		}
		if(newOrderInfo.getTotalPrice() != 0) {
			order.setTotalPrice(newOrderInfo.getTotalPrice());
		}
		if(newOrderInfo.getUser() != null) {
			order.setUser(newOrderInfo.getUser());
		}
		return orderRepository.save(order);
	}

	@Transactional
	public void deleteOrder(int id) {
		OrderModel order = orderRepository.findById(id);
		if(order == null) {
			throw new ResourceNotFoundException("Order with ID: " + id + " not found!");
		}

		for (OrderItemModel item : order.getOrderList()) {
			ProductModel product = productRepository.findById(item.getProduct().getId());
			if (product != null) {
				product.setStockQuantity(product.getStockQuantity() + item.getQuantity());
				productRepository.save(product);
			}
		}
		orderRepository.delete(order);
	}
	
}
