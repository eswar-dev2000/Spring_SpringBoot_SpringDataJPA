package com.nit.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.Appconfig;
import com.nit.sbeans.PersonInfo;

public class PropertiesFileTest {

	public static void main(String[] args) {
		//Create IOC container 
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Appconfig.class);
		//get Spring beans class obj ref
		PersonInfo pn=ctx.getBean("pInfo",PersonInfo.class);
		System.out.println(pn);
	}

}
