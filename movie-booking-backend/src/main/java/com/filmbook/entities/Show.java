package com.filmbook.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="show_table")

public class Show {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer show_id;
	private LocalTime show_time;
	private LocalDate show_date;
	//Chatgpt
	@ManyToOne
    @JoinColumn(name = "movie_id") // ✅ required for the owning side
    private Movie movie;
	
	@OneToMany(mappedBy = "show" , cascade = CascadeType.ALL)
	private List<ShowSeat> showSeatList = new ArrayList<>();
	
	@OneToMany(mappedBy = "show" , cascade = CascadeType.ALL)
	private List<Ticket> showTicket = new ArrayList<>();
	
	@ManyToOne
	@JoinColumn(name="theater_id")
	private Theater theater;

	public Theater getTheater() {
		return theater;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	public Integer getShow_id() {
		return show_id;
	}

	public void setShow_id(Integer show_id) {
		this.show_id = show_id;
	}

	public LocalTime getShow_time() {
		return show_time;
	}

	public void setShow_time(LocalTime show_time) {
		this.show_time = show_time;
	}

	public LocalDate getShow_date() {
		return show_date;
	}

	public void setShow_date(LocalDate show_date) {
		this.show_date = show_date;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public List<ShowSeat> getShowSeatList() {
		return showSeatList;
	}

	public void setShowSeatList(List<ShowSeat> showSeatList) {
		this.showSeatList = showSeatList;
	}

	public List<Ticket> getShowTicket() {
		return showTicket;
	}

	public void setShowTicket(List<Ticket> showTicket) {
		this.showTicket = showTicket;
	}

	public Show() {
		super();
	}
}
