package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WeekDayAnalazer;
import com.nit.cfgs.ApplicationCfg;

public class DependInjection {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(ApplicationCfg.class);
		WeekDayAnalazer www=(WeekDayAnalazer)ctx.getBean("www");
		String sn=www.show("Dhyam");
		System.out.println("Results:-"+sn);
		ctx.close();
	}

}
