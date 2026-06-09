package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbeans.Vehicle;

public class FactoryBeanTest {

	public static void main(String[] args) {
		//creating IOC Container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get spring beans ref obj
		Vehicle v=ctx.getBean("vehicle",Vehicle.class);
		//b.method
		v.journey("hyd", "kurnool");
		//close() connection
		ctx.close();
		

	}

}
