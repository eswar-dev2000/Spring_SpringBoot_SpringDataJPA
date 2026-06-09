package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	@Autowired
	private Engine engine;
	//b .methods
	public void journey(String sStart,String sStop) {
		System.out.println("The journey is started at......"+sStart);
		engine.start();
		System.out.println("The journey is going on.......");
		System.out.println("The journey is stopped at......."+sStop);
		
	}

}
