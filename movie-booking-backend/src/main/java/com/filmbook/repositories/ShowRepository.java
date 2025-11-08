package com.filmbook.repositories;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.filmbook.entities.Show;
import com.filmbook.response.ShowResponse;

public interface ShowRepository extends JpaRepository<Show, Integer> {
	@Query("SELECT s FROM Show s WHERE s.movie.movieId = :movieId")
	List<ShowResponse> findShowsByMovieId(Integer movieId);
}
