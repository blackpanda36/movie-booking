package com.filmbook.repositories;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.filmbook.entities.Movie;
import com.filmbook.response.MovieResponse;

public interface MovieRepository extends JpaRepository<Movie, Integer>{
	Movie findByMovieName(String movie_name);
	@Query("select new com.filmbook.response.MovieResponse(m.movieId,m.movieName,m.duration,m.rating,m.posterURL,m.releaseDate) from Movie m")
	List<MovieResponse> findAllMovies();
}
