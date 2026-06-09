package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Hotel;

@SpringBootApplication
public class BootProj06ValueAnnotationApplication {

	public static void main(String[] args) {
		// Creating IOC container
		ConfigurableApplicationContext ctx = SpringApplication.run(BootProj06ValueAnnotationApplication.class, args);
		// get Hotel Object
		Hotel hotel = ctx.getBean("hotel", Hotel.class);
		System.out.println(hotel);
		// close the IOC Container
		ctx.close();
	}

}
