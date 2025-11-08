package com.filmbook.convertor;

import com.filmbook.entities.User;
import com.filmbook.request.UserRequest;

public class UserConvertor {
	public static User UserDtoToUser(UserRequest userRequest ) {
		User user = new User();
		user.setUser_name(userRequest.getUser_name());
		user.setUser_email(userRequest.getEmail());
		user.setUser_phno(userRequest.getUser_phno());
		user.setUser_password(userRequest.getPassword());
		return user;
	}
}
