package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WeekDayAnalazer;
import com.nit.cfgs.Applicationcfg;

public class DependentInjection {
	public static void main(String[] args) {
AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Applicationcfg.class);
WeekDayAnalazer wda=(WeekDayAnalazer)ctx.getBean("wda");
String s=wda.week("HArshi");
System.out.println("Result:-"+s);
ctx.close();
}
}
