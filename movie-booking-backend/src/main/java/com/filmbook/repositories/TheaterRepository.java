package com.filmbook.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmbook.entities.Theater;

public interface TheaterRepository extends JpaRepository<Theater, Integer>{
	Theater findByLocation(String Location);
}


