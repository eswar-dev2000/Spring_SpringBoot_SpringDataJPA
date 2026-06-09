package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public final class Vehicle {
	@Qualifier("eFactory")
	@Autowired
	private IEngine engine;//Has-properity
	//b.methods
	public void journey(String startPlace,String stopPlace) {
		System.out.println("journey is started from starting place is::"+startPlace );
		engine.startEngine();
		System.out.println("---journey is go on from starting place is::"+startPlace+"to "+stopPlace);
		System.out.println("journey is stopped::"+stopPlace);
		engine.stopEngine();
	}

}
