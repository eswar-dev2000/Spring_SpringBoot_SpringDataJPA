package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WeekDayAnalazer;
import com.nit.cfg.ApplicationCfg;

public class DependentInjection {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(ApplicationCfg.class);
		WeekDayAnalazer wda=(WeekDayAnalazer)ctx.getBean("wda");
		String sn=wda.show("Bhunna");
		System.out.println("Results:-"+sn);
		ctx.close();
	}

}
