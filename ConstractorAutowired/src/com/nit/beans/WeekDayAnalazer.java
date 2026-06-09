package com.nit.beans;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wda")
public class WeekDayAnalazer {
	private LocalDate date;
	private LocalTime time;

	//@Autowired
	public WeekDayAnalazer() {
		System.out.println("WeekDayAnalazer.WeekDayAnalazer()::0-param constractor");

	}

	@Autowired
	public WeekDayAnalazer(LocalDate date, LocalTime time) {
		this.date = date;
		this.time = time;
	}

  // @Autowired
	public WeekDayAnalazer(LocalDate date) {
		super();
		this.date = date;
	}

	//@Autowired
	public WeekDayAnalazer(LocalTime time) {
		super();
		this.time = time;
	}
/*	@Autowired
	public void setTime(LocalTime time) {
		this.time=time;
		System.out.println("WeekDayAnalazer.setTime()");
		
	}*/
	public String week(String user) {
		int wno = date.getDayOfWeek().getValue();
		if (wno >= 1 && wno <= 5)
			return "Happy Working Day::" + user+"....."+date+"......"+time;
		else
			return "Happy The weekEnd::" + user+"....."+date+"......"+time;


	}

}
