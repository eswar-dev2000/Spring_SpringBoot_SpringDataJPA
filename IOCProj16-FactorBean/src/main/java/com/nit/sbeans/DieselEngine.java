package com.nit.sbeans;

import org.springframework.stereotype.Component;

//DieselEngine.java
@Component("dEngine")
public class DieselEngine implements IEngine{
	

	public DieselEngine() {
		System.out.println("DieselEngine::0-param constructor ");
	}

	@Override
	public void startEngine() {
		System.out.println("DieselEngine::DieselEngine is started");
	}

	@Override
	public void stopEngine() {
		System.out.println("DieselEngine:: DieselEngine is stopped");
	}

}
