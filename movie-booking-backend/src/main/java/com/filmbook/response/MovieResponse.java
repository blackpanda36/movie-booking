package com.filmbook.response;

import java.time.LocalDate;
import java.util.List;

import com.filmbook.entities.Show;

public class MovieResponse {
	private Integer movieId;
	private String movieName;
	private Integer duration;
	private Double rating;
	private String posterURL;
	private LocalDate releaseDate;
	private List<ShowResponse> showList;
	
	
	
	public Integer getMovieId() {
		return movieId;
	}
	public void setMovieId(Integer movieId) {
		this.movieId = movieId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public Integer getDuration() {
		return duration;
	}
	public void setDuration(Integer duration) {
		this.duration = duration;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	public String getPosterURL() {
		return posterURL;
	}
	public void setPosterURL(String posterURL) {
		this.posterURL = posterURL;
	}
	public LocalDate getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}
	
	public List<ShowResponse> getShowList() {
		return showList;
	}
	public void setShowList(List<ShowResponse> showList) {
		this.showList = showList;
	}
	public MovieResponse(Integer movieId ,String movieName, Integer duration, Double rating, String posterURL, LocalDate releaseDate ) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.duration = duration;
		this.rating = rating;
		this.posterURL = posterURL;
		this.releaseDate = releaseDate;
	}
	public MovieResponse() {
		super();
	}
}
