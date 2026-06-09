package com.nit.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.Flilpcart;
import com.nit.config.AppConfig;


public class StrategyDPTest {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
	Flilpcart fk=ctx.getBean("fk",Flilpcart.class);
	String resmsg=fk.shopping(new String[] {"Shirt","pant","short"},new double[] {4000.0,5000.0,50000});
	System.out.println(resmsg);
	ctx.close();
	
	}

}
