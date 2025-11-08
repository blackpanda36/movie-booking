package com.filmbook.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmbook.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	public Optional<User> findByUserEmail(String user_email);
}
