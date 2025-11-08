package com.filmbook.convertor;

import com.filmbook.entities.Show;
import com.filmbook.request.ShowRequest;

public class ShowConvertor {
	public static Show showDtoToShow(ShowRequest showRequest) {
		Show show = new Show();
		show.setShow_date(showRequest.getShow_date());
		show.setShow_time(showRequest.getShow_time());
		return show;
	}
}
