package com.nit.beans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wda")
public class WeeKDayAnalazer {
	@Autowired
	private LocalTime time;
	@Autowired
	private LocalDate date;
	
	
	public String showWeekDay(String user) {
		int wno = date.getDayOfWeek().getValue();
		if (wno >= 1 && wno <= 5)
			return "Happy Working Day::" + user+"....."+date+"......"+time;
		else
			return "Happy The weekEnd::" + user+"....."+date+"......"+time;


	}

}
