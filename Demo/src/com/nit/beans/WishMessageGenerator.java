package com.nit.beans;

import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("wmg")
public class WishMessageGenerator {
	private LocalTime time;
	public WishMessageGenerator() {
		System.out.println("WishMessageGenerator.WishMessageGenerator()");
	}
	@Autowired
	public void setTime(LocalTime time) {
		this.time=time;
	}
	public String wishMessage(String user) {
		int wish=time.getHour();
		if(wish>6 && wish<=10)
			return "Good Morning::"+user;
		else if(wish>11 && wish<=16)
			return "Good AfterNoon::"+user;
		else if(wish>17 && wish<=20)
			return "Good Evening::"+user;
		else
			return "Good Night::"+user;
		
	}
	public String  wish(String user) {
		return "Hello Eshwar"+user;
	}
}
