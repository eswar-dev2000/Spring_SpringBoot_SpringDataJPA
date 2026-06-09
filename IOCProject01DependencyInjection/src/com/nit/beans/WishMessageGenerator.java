package com.nit.beans;//(target class)

import java.time.LocalTime;

public class WishMessageGenerator {
	private LocalTime time;//composition
	public void setTime(LocalTime time) {//setter method
		this.time=time;
	}
	public String generateMessage(String user) {//b logic method
		int hour=time.getHour();//get current hour of the day
		if(hour<12)//generate wish message
			return "GOOD MORNING"+user;
		else if(hour<16)
		return "GOOD AFTERNOON"+user;
		else if(hour<20)
			return "GOOD EVENING"+user;
		else 
			return "GOOD NIGHT"+user;
		
	}
	
}
