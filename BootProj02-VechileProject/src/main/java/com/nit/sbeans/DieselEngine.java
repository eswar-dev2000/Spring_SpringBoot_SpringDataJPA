package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("dEngine")
public class DieselEngine implements Engine{
     public DieselEngine() {
    	 System.out.println("DieselEngine 0-param constructor is loaded");
     }
	@Override
	public void start() {
		System.out.println("DieselEngine.start():: DieselEngine is Started");
	}

	@Override
	public void stop() {
		System.out.println("DieselEngine.stop()::DieselEngine is Stopped");
	}

}
