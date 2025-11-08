package com.filmbook.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;

import com.filmbook.convertor.MovieConvertor;
import com.filmbook.entities.Movie;
import com.filmbook.exception.MovieAlreadyExistsException;
import com.filmbook.repositories.MovieRepository;
import com.filmbook.repositories.ShowRepository;
import com.filmbook.request.MovieRequest;
import com.filmbook.response.MovieResponse;

@Service
public class MovieService {
	@Autowired
	private MovieRepository movieRepository;
	@Autowired
	private ShowRepository showRepository;
	
	public String addMovie(MovieRequest movieRequest) {
		Movie movieByName = movieRepository.findByMovieName(movieRequest.getMovieName());
		if(movieByName!=null && movieByName.getLanguage().equals(movieRequest.getLanguage())){
			throw new MovieAlreadyExistsException();
		}
		Movie movie = MovieConvertor.movieDtoToMovie(movieRequest);
		movieRepository.save(movie);
		return "this movie has been saved successfully";
	} 
	
	public List<MovieResponse> getMovies() {
		List<MovieResponse> movieResponseList =movieRepository.findAllMovies();
		for(MovieResponse ms:movieResponseList) {
			ms.setShowList(showRepository.findShowsByMovieId(1));
		}
		return movieResponseList;
	}
}
