package com.nit.beans;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("sf")
public class SessionFinder {
	
	private LocalDate date;
	
	public SessionFinder() {
		System.out.println("SessionFinder.SessionFinder()");
	}
	@Autowired
	public void setDate(LocalDate date) {
		this.date=date;
	}
	public String ShowSession() {
		System.out.println("SessionFinder.ShowSession()");
		int month=date.getMonthValue();
		DayOfWeek day =date.getDayOfWeek();
		System.out.println(day);
		if(month>=3 && month<=6)
		return"Summer session";
		else if(month>=7 && month<=10)
		return"Rainny season";
		else 
		return"Winnter session";
		
	}
}
