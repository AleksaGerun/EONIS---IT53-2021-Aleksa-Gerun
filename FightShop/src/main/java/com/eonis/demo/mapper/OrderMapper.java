package com.eonis.demo.mapper;

import java.util.List;

import com.eonis.demo.dto.OrderDTO;
import com.eonis.demo.model.OrderModel;

public final class OrderMapper {

	private OrderMapper() {

	}

	public static OrderDTO toDTO(OrderModel order) {
		if (order == null) {
			return null;
		}
		return new OrderDTO(order.getId(), UserMapper.toDTO(order.getUser()), order.getTotalPrice(),
				order.getOrderDate(), order.getStatus(), OrderItemMapper.toDTOList(order.getOrderList()));
	}

	public static List<OrderDTO> toDTOList(List<OrderModel> orders) {
		return orders.stream().map(OrderMapper::toDTO).toList();
	}

}
