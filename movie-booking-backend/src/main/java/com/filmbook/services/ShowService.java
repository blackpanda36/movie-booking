package com.filmbook.services;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmbook.convertor.ShowConvertor;
import com.filmbook.entities.Movie;
import com.filmbook.entities.Show;
import com.filmbook.entities.ShowSeat;
import com.filmbook.entities.Theater;
import com.filmbook.entities.TheaterSeat;
import com.filmbook.enums.SeatType;
import com.filmbook.exception.MovieNotExistException;
import com.filmbook.exception.ShowDoesNotExistException;
import com.filmbook.repositories.MovieRepository;
import com.filmbook.repositories.ShowRepository;
import com.filmbook.request.ShowRequest;
import com.filmbook.request.ShowSeatRequest;

@Service
public class ShowService {
	@Autowired
	private MovieRepository movieRepository;
	@Autowired
	private ShowRepository showRepository;
	
	public String addShow(ShowRequest showRequest) {
		Show show = ShowConvertor.showDtoToShow(showRequest);
		Optional<Movie> optMovie = movieRepository.findById(showRequest.getMovie_id());
		if(optMovie.isEmpty()) {
			throw new MovieNotExistException();
		}
		Movie movie = optMovie.orElse(null);
		show.setMovie(movie);
		showRepository.save(show);
		movie.getShows().add(show);
		movieRepository.save(movie);
		return "show saved successfully";
	}
	
	public String assosiateShowSeats(ShowSeatRequest showSeatRequest) {
		Optional<Show> showOpt = showRepository.findById(showSeatRequest.getShow_id());
		if(showOpt.isEmpty()) {
			throw new ShowDoesNotExistException();
		}
		Show show = showOpt.get();
		Theater theater = show.getTheater();
		List<TheaterSeat> theaterSeatList = theater.getTheaterSeatList();
		List<ShowSeat> showSeatList = show.getShowSeatList();
		for (TheaterSeat theaterSeat : theaterSeatList) {
			ShowSeat showSeat = new ShowSeat();
			showSeat.setSeat_no(theaterSeat.getSeatNo());
			showSeat.setSeat_type(theaterSeat.getSeatType());
			if(theaterSeat.getSeatType()==SeatType.NORAML) {
				showSeat.setPrice(showSeatRequest.getPriceOfClassicSeat());
			}
			else {
				showSeat.setPrice(showSeatRequest.getPriceOfPremiumSeat());
			}
			showSeat.setShow(show);
			showSeat.setAvailable(true);
			showSeatList.add(showSeat);
		}
		showRepository.save(show);
		return "show seats have been associated successfully";
	}
}
