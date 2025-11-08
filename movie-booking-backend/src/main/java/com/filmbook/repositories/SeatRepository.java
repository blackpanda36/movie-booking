package com.filmbook.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.filmbook.entities.ShowSeat;
import com.filmbook.response.SeatResponse;

public interface SeatRepository extends JpaRepository<ShowSeat, Integer>{

	@Query("select new com.filmbook.response.SeatResponse(s.seat_id,s.seat_type,s.seat_no,s.price,s.isAvailable) from ShowSeat s where s.show.show_id = :screenId")
	public List<SeatResponse> findAllSeats(int screenId);

}
