package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.Config.AppConfig;
import com.nit.beans.Flipcart;

public class Stategy {
	public static void main(String[] args) {
		//create IOC container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get target Spring bean class obj ref
		Flipcart fk=ctx.getBean("fk",Flipcart.class);
		//method calling
		String resmsg=fk.shopping(new String[] {"pant","shirt","shorts" ,"t shirt"},new double[] {9000,8000,7896,3456});
		System.out.println(resmsg);
		//close the ioc container
		ctx.close();
	}

}
