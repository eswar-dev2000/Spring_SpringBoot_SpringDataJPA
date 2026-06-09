/*By using setter methods in annotations*/
package com.nit.beans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("wda")
public class WeekDateAnalazer {
	private LocalDate date;
	private LocalTime time;
	
	public WeekDateAnalazer() {
		System.out.println("WeekDateAnalazer.WeeKDateAnalazer()");
	}
	@Autowired
	public void setDate(LocalDate date) {
		this.date=date;	
	}
	@Autowired
	public void setTime(LocalTime time) {
		this.time=time;
	}
	public String showWeekDay(String user) {
		int wno = date.getDayOfWeek().getValue();
		if (wno >= 1 && wno <= 5)
			return "Happy Working Day::" + user+"....."+date+"......"+time;
		else
			return "Happy The weekEnd::" + user+"....."+date+"......"+time;


	}

}
