package com.eonis.demo.mapper;

import java.util.List;

import com.eonis.demo.dto.UserDTO;
import com.eonis.demo.model.UserModel;

public final class UserMapper {

	private UserMapper() {

	}

	public static UserDTO toDTO(UserModel user) {
		if (user == null) {
			return null;
		}
		return new UserDTO(user.getId(), user.getUsername(), user.getEmail(), user.getRole());
	}

	public static List<UserDTO> toDTOList(List<UserModel> users) {
		return users.stream().map(UserMapper::toDTO).toList();
	}

}
