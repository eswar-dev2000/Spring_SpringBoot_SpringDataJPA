package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.beans.WishMessageGenerator;
import com.nit.cfgs.AppConfig;

public class Test {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		WishMessageGenerator wmg=(WishMessageGenerator)ctx.getBean("wmg");
		String res=wmg.wishMessage("DHYAM");
		String res1=wmg.wish("Dhyam");
		System.out.println(res);
		System.out.println(res1);
		ctx.close();
	}

}
