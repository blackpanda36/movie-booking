package com.filmbook.convertor;

import com.filmbook.entities.Movie;
import com.filmbook.request.MovieRequest;

public class MovieConvertor {
	public static Movie movieDtoToMovie(MovieRequest movieRequest) {
		Movie movie = new Movie();
		movie.setDuration(movieRequest.getDuration());
		movie.setGenre(movieRequest.getGenre());
		movie.setLanguage(movieRequest.getLanguage());
		movie.setMovieName(movieRequest.getMovieName());
		movie.setPosterURL(movieRequest.getPosterURL());
		movie.setRating(movieRequest.getRating());
		movie.setReleaseDate(movieRequest.getReleaseDate());
		return movie;
	}
}
