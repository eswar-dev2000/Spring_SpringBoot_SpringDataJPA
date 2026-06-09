package com.nit.client;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.cfgs.AppConfig;

public class Spring_L18nTest {

	public static void main(String[] args) {
		//creating IOC container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//read language code and country code from the end user
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter language code::");
		String language=scn.next();
		System.out.println("Enter country code::");
		String country=scn.next();
		//prepare Local obj having language code+countrycode
		Locale locale=new Locale(language,country);
		//read the message from the locale specific properties file using the ctx.getMessage()
		String msg1=ctx.getMessage("welcome.msg",new Object[] {"ESWAR"},locale);
		String msg2=ctx.getMessage("goodbye.msg",new Object[] {"ESWAR"},locale);
		String msg3=ctx.getMessage("application.title",new Object[] {"ESWAR"},locale);
		String msg4=ctx.getMessage("wish.message",new Object[] {"ESWAR"},locale);
		//display the message
		System.out.println(msg1+"    "+msg2+"    "+msg3+"      "+msg4);
		//close the container
		ctx.close();
	}

}
