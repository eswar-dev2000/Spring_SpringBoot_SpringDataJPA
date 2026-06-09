package com.nit.beans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("wda")
public class WeekDayAnalazer {
	private LocalTime time;
	private LocalDate date;
	@Autowired
	public void putDate(LocalDate date) {
		System.out.println("WeekDayAnalazer.putDate()");
		this.date=date;
	}
	@Autowired
	public void pushTime(LocalTime time) {
		System.out.println("WeekDayAnalazer.pushTime()");
		this.time=time;
	}
	public String show(String user) {
		int wno = date.getDayOfWeek().getValue();
		if (wno >= 1 && wno <= 5)
			return "Happy Working Day::" + user+"....."+date+"......"+time;
		else
			return "Happy The weekEnd::" + user+"....."+date+"......"+time;

	}

}
