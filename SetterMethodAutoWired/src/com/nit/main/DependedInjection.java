package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WeekDateAnalazer;
import com.nit.cfgs.ApplicationCfg;

public class DependedInjection {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(ApplicationCfg.class);
         WeekDateAnalazer wda=(WeekDateAnalazer)ctx.getBean("wda");
         String res=wda.showWeekDay("Eswar");
         System.out.println("Resuts:-"+res);
         ctx.close();
	}

}
