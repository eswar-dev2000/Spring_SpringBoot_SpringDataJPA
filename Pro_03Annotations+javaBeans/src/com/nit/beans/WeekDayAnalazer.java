package com.nit.beans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wda")
public class WeekDayAnalazer {
	private LocalDate date;

	public WeekDayAnalazer() {
		System.out.println("WeekDayAnalazer.WeekDayAnalazer()");
	}

	@Autowired
	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String generateWorkMessage(String user) {
		int wno = date.getDayOfWeek().getValue();
		if (wno >= 1 && wno <= 5)
			return "Happy Working Day::" + user;
		else
			return "Happy The weekEnd::" + user;

	}

}
