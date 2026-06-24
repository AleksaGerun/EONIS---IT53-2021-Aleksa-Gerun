package com.eonis.demo.mapper;

import java.util.List;

import com.eonis.demo.dto.OrderItemDTO;
import com.eonis.demo.model.OrderItemModel;

public final class OrderItemMapper {

	private OrderItemMapper() {

	}

	public static OrderItemDTO toDTO(OrderItemModel orderItem) {
		if (orderItem == null) {
			return null;
		}
		return new OrderItemDTO(orderItem.getId(), ProductMapper.toDTO(orderItem.getProduct()),
				orderItem.getPrice(), orderItem.getQuantity());
	}

	public static List<OrderItemDTO> toDTOList(List<OrderItemModel> orderItems) {
		return orderItems.stream().map(OrderItemMapper::toDTO).toList();
	}

}
