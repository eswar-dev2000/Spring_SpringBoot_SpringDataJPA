package com.nit.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sBeans.CheckingVotingEligibility;

public class SpringBeanLifeCycleTest {

	public static void main(String[] args) {
		//creating IOC container
	AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
	//get Target spring bean class obj ref
	CheckingVotingEligibility voter=ctx.getBean("vote",CheckingVotingEligibility .class);
	//invoke methods
	try {
		String results=voter.checkElgibility();
		System.out.println(results);
	}catch(Exception e){
		e.printStackTrace();
	}
	//close the cointainer
	ctx.close();

	}

}
