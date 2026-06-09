package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("eEngine")
public class EletricalEngine implements Engine{
      public EletricalEngine() {
    	  System.out.println("EletricalEngine 0-param constructor is loaded");
      }
	@Override
	public void start() {
		System.out.println("EletricalEngine.start()::EletricalEngine is Started");
	}

	@Override
	public void stop() {
		System.out.println("EletricalEngine.stop()::EletricalEngine is Stopped");

	}

}
