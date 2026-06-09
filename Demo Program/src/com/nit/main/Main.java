package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.beans.Addition;


public class Main {public static void main(String[] args) {
	FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/nit/cfgs/application.xml");
	Object obj=ctx.getBean("wmg");
	Addition add=(Addition)obj;
	add.add();
	add.sub();
	//System.out.println(add.c);
	
	ctx.close();

}
}