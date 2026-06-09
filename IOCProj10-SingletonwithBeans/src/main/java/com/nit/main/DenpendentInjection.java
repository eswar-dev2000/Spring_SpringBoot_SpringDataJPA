package com.nit.main;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.cfgs.Applicationconfig;
import com.nit.sbeans.WeekDayAnalyzer;


public class DenpendentInjection {

	public static void main(String[] args) {
		//Ioc
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Applicationconfig.class);
		//
		WeekDayAnalyzer wda=ctx.getBean("wda",WeekDayAnalyzer.class);
		WeekDayAnalyzer wda2 =ctx.getBean("wda",WeekDayAnalyzer.class);
		System.out.println(wda.hashCode()+" "+wda2.hashCode());
		wda.Wish();
		
		System.out.println(wda==wda2);
		String msg=wda.analyzeDay("ABNS");
		System.out.println("ALL bean id count:-"+ctx.getBeanDefinitionCount());
		System.out.println("ALL bean name:-"+Arrays.toString(ctx.getBeanDefinitionNames()));
		
		AnnotationConfigApplicationContext ctx1=new AnnotationConfigApplicationContext(Applicationconfig.class);
		//
		WeekDayAnalyzer wda3=ctx1.getBean("wda",WeekDayAnalyzer.class);
		WeekDayAnalyzer wda4 =ctx1.getBean("wda",WeekDayAnalyzer.class);
		System.out.println(wda3.hashCode()+" "+wda4.hashCode());
		System.out.println(wda3==wda2);
	}

}
