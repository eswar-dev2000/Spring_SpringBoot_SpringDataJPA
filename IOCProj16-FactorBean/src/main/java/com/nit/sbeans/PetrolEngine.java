package com.nit.sbeans;

import org.springframework.stereotype.Component;

//PetrolEngine class
@Component("pEngine")
public class PetrolEngine implements IEngine {

	public PetrolEngine() {
		System.out.println("PertolEngine::0-param constructor");
	}

	@Override
	public void startEngine() {
		System.out.println("PetrolEngine::Petrol Engine is started");
		
		
	}

	@Override
	public void stopEngine() {
		System.out.println("PetrolEngine::Petrol Engine is started");
		
		
		
	}

	
}
