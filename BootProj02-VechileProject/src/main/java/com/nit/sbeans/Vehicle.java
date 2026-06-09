package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	@Autowired // field injection
	@Qualifier("eEngine")//Here 
	private Engine engine;

	public Vehicle() {
		System.out.println("Vehicle 0-Param constructor is loaded");
	}

	// b.methods
	public void journey(String sPlace, String dPlace) {
		System.out.println("Vehicle.journey()");
		engine.start();
		System.out.println("journey is started at::" + sPlace);
		System.out.println("journey is going on.......");
		engine.stop();
		System.out.println("journey is stopped at::" + dPlace);
	}

}
