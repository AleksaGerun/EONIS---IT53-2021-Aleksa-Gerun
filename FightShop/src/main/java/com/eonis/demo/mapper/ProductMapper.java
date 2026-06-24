package com.eonis.demo.mapper;

import java.util.List;

import com.eonis.demo.dto.ProductDTO;
import com.eonis.demo.model.ProductModel;

public final class ProductMapper {

	private ProductMapper() {

	}

	public static ProductDTO toDTO(ProductModel product) {
		if (product == null) {
			return null;
		}
		return new ProductDTO(product.getId(), product.getName(), product.getDescription(), product.getPrice(),
				product.getCategory(), product.getImageUrl(), product.getStockQuantity(), product.getSize(),
				product.getWeight());
	}

	public static List<ProductDTO> toDTOList(List<ProductModel> products) {
		return products.stream().map(ProductMapper::toDTO).toList();
	}

}
