package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.beans.SessionFinder;

public class DependencyInjection {

	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/nit/cfgs/applicationContext.xml");
		SessionFinder finder=(SessionFinder)ctx.getBean("sf");
		String results=finder.ShowSession();
		System.out.println("Session Name:-"+results);

	}

}
