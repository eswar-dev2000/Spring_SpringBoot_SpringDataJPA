package com.nit.sbeans;

import org.springframework.stereotype.Component;

//EletricEngine.java
@Component("eEngine")
public class EletricEngine implements IEngine {
   
	public EletricEngine() {
		System.out.println("EletricEngine::0-Param costructor");
	}

	@Override
	public void startEngine() {
		System.out.println("EletricEngine::Eletric Engine is started");
		
	}

	@Override
	public void stopEngine() {
		System.out.println("EletricEngine::Eletric Engine is Stopped");
		
	}

}
