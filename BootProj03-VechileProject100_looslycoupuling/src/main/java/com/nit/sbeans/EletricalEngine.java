package com.nit.sbeans;

import org.springframework.stereotype.Component;


public class EletricalEngine implements Engine{

	@Override
	public void start() {
		System.out.println("EletricalEngine::start()");
	}

	@Override
	public void stop() {
		System.out.println("EletricalEngine::stop()");
		
	}

}
