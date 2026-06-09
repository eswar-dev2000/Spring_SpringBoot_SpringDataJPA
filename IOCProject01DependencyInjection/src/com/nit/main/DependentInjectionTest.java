package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.beans.WishMessageGenerator;

public class DependentInjectionTest {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/nit/cfgs/applicationContext.xml");
		Object obj=ctx.getBean("wmg");
		WishMessageGenerator generator=(WishMessageGenerator)obj;
		String msg=generator.generateMessage("ESWAR");
		System.out.println(msg);
		ctx.close();
	}

}
