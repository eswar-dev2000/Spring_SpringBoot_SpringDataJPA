package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WeekDayAnalazer;
import com.nit.cfgs.AppConfig;

public class DependencyInjectionTest {

	public static void main(String[] args) {
		
	 AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
      WeekDayAnalazer wda=(WeekDayAnalazer)ctx.getBean("wda");
      String results=wda.generateWorkMessage("ESWAR");
      System.out.println("Results:-"+results);
      ctx.close();
	}

}
