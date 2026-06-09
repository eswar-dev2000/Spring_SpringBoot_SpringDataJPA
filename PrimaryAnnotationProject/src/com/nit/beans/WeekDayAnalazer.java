package com.nit.beans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("www")
public class WeekDayAnalazer {
	private LocalDate date;
	private LocalTime time;
	public WeekDayAnalazer(LocalDate date, LocalTime time) {
		super();
		this.date = date;
		this.time = time;
	}
	@Autowired
	public void setDate(LocalDate date) {
		this.date = date;
	}
	@Autowired
	public void setTime(LocalTime time) {
		this.time = time;
	}
	public String show(String user) {
		int wno = date.getDayOfWeek().getValue();
		if (wno >= 1 && wno <= 5)
			return "Happy Working Day::" + user+"....."+date+"......"+time;
		else
			return "Happy The weekEnd::" + user+"....."+date+"......"+time;

	
	

}
