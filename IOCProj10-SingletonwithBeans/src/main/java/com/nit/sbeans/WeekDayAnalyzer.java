package com.nit.sbeans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Component("wda")
@Scope("prototype")
public class WeekDayAnalyzer {
    //@Autowired
	private LocalTime time;//Has 
	//@Autowired
	private LocalDate date;//HasS
	
	public WeekDayAnalyzer() {
		System.out.println("WeekDayAnalyzer.WeekDayAnalyzer()");
	}
	public void Wish() {
		System.out.println("Hello");
	}
	//create constructor injection
    // @Autowired
	public WeekDayAnalyzer(LocalDate date) {
		this.date=date;
		System.out.println("one param constractor date injection");
	}
	//@Autowired
	
	public WeekDayAnalyzer(LocalDate date,LocalTime time) {
		this.date=date;
		this.time=time;
		System.out.println("Constructor injection");
	}
	//setter injection
	@Autowired
	
	public void setDate(LocalDate date) {
		this.date=date;
	}
	@Autowired
	public void setTime(LocalTime time) {
		this.time=time;
	}
	//normal injection
	//@Autowired
	public void getDate(LocalDate date) {
		this.date=date;
	}
	//@Autowired
	public void getTime(LocalTime time) {
		this.time=time;
	}
	public String analyzeDay(String user) {
        int day = date.getDayOfWeek().getValue();

        if (day == 6 || day == 7) {
            System.out.println("Today is Weekend 😎");
        } else {
            System.out.println("Today is Working Day 💼");
        }

        System.out.println("Current Time : " + time);
		return user;
    }

}

