package com.eonis.demo.dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {

	private int id;
	private UserDTO user;
	private double totalPrice;
	private LocalDateTime orderDate;
	private String status;
	private List<OrderItemDTO> orderList;

	public OrderDTO() {

	}

	public OrderDTO(int id, UserDTO user, double totalPrice, LocalDateTime orderDate, String status,
			List<OrderItemDTO> orderList) {
		this.id = id;
		this.user = user;
		this.totalPrice = totalPrice;
		this.orderDate = orderDate;
		this.status = status;
		this.orderList = orderList;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public UserDTO getUser() {
		return user;
	}

	public void setUser(UserDTO user) {
		this.user = user;
	}

	public double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<OrderItemDTO> getOrderList() {
		return orderList;
	}

	public void setOrderList(List<OrderItemDTO> orderList) {
		this.orderList = orderList;
	}

}
