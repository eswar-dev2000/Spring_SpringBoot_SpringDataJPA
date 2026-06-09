package com.nit.beans;


import java.time.LocalDateTime;
import java.time.LocalTime;

public class WishMessageGenerator {
	private LocalTime time;
	private int age;
	public  WishMessageGenerator(LocalTime time,int age) {
		this.time=time;
	     this.age=age;
	System.out.println("WishMessageGenerator.WishMessageGenerator()");
	
	}
	public void setTime(LocalTime time) {
		this.time=time;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	public String generateWishMessage(String user) {
		System.out.println("WishMessageGenerator.generateWishMessage()");
		int hour=time.getHour();
		System.out.println(LocalDateTime.now());
		if(hour<12)
			return "GOOD MORNING" +user;
		else if(hour<16)
			return "GOOD AFTERNOON"+user+age;
		else if(hour<20)
			return "GOOD EVENING "+user+" "+age;
		else
			return "GOOD NIGHT"+user;
	}

}
