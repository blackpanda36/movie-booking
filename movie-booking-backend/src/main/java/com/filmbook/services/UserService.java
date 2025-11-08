package com.filmbook.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmbook.convertor.UserConvertor;
import com.filmbook.entities.User;
import com.filmbook.exception.UserExistsException;
import com.filmbook.repositories.UserRepository;
import com.filmbook.request.UserRequest;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public String addUser(UserRequest userRequest) {
		System.out.println(userRequest.getEmail());
		System.out.println(userRequest.getUser_name());
		System.out.println(userRequest.getUser_phno());
		Optional<User> userData = userRepository.findByUserEmail(userRequest.getEmail());
		if(userData.isPresent()) {
			throw new UserExistsException();
		}
		User user = UserConvertor.UserDtoToUser(userRequest);
		userRepository.save(user);
		return "user saved succefully";
	}
}
