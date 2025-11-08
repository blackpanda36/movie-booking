package com.filmbook.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name="theater")
public class Theater {
	public int getId() {
		return id;
	}
	public void setId(int id) {
	}
	public List<TheaterSeat> getTheaterSeatList() {
		return theaterSeatList;
	}
	public void setTheaterSeatList(List<TheaterSeat> theaterSeatList) {
		this.theaterSeatList = theaterSeatList;
	}
	public List<Show> getShowList() {
		return showList;
	}
	public void setShowList(List<Show> showList) {
		this.showList = showList;
	}
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String location;
	
	@OneToMany(mappedBy = "theater",cascade = CascadeType.ALL)
	private List<TheaterSeat> theaterSeatList = new ArrayList<>();
	
	@OneToMany(mappedBy = "theater", cascade = CascadeType.ALL)
	private List<Show> showList = new ArrayList<>();
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Theater() {
		super();
	}
}
