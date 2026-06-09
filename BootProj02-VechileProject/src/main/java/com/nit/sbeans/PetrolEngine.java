package com.nit.sbeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("pEngine")
@Primary
public class PetrolEngine implements Engine{
       public PetrolEngine() {
    	   System.out.println("PetrolEngine 0-param constructor");
       }
	@Override
	public void start() {
		System.out.println("Petrol Engine .start():: Engine Started");
		
	}

	@Override
	public void stop() {
		System.out.println("Petrol Engine .stop():: Engine Stopped");
		
	}

}
