package com.nit.main;


import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.beans.WishMessageGenerator;

public class DependencyInjection {

	public static void main(String[] args) {
	FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("E:\\NTSPMS916\\IOCProject02DependencyInjection\\src\\com\\nit\\cfgs\\application.xml");
		//src/com/nit/cfgs/application.xml
	//E:\NTSPMS916\IOCProject02DependencyInjection\src\com\nit\cfgs\application.xml
     Object obj=ctx.getBean("mg");
	WishMessageGenerator generator=(WishMessageGenerator)obj;
	String msg=generator.generateWishMessage("ESWAR");
	System.out.println(msg);
	ctx.close();
	}

}
