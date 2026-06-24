package com.eonis.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eonis.demo.model.OrderModel;

@Repository
public interface OrderRepository extends JpaRepository<OrderModel, Integer>{
	
	public List<OrderModel> findByUserId(int userId);
	public OrderModel findById(int orderId);
}
