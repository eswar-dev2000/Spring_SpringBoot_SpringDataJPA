package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.beans.WishMessageGenerator;
import com.nit.cfgs.StudentDetails;

public class DependentInjection {
 public static void main(String[] args) {
	 
	 
	 FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext

			 Object obj=ctx.getBean("mg");
		StudentDetails generator=(StudentDetails)obj;
		String msg=generator.generateWishMessage("ESWAR");
		System.out.println(msg);
		ctx.close();

 
 
 }
}
