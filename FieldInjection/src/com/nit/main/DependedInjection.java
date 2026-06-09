package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WeeKDayAnalazer;
import com.nit.cfg.ApplicationCfg;

public class DependedInjection {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(ApplicationCfg.class);
		WeeKDayAnalazer wda=(WeeKDayAnalazer)ctx.getBean("wda");
		String s=wda.showWeekDay("Kiran");
		System.out.println("Result;-"+s);
		ctx.close();
	}

}
