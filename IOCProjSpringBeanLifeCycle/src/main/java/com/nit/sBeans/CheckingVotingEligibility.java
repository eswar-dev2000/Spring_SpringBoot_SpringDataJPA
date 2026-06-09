package com.nit.sBeans;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

//CheckingVoting Eligibility.java
@Component("vote")
@PropertySource("com/nit/commons/info.properties")
public class CheckingVotingEligibility {
	@Value("${voter.id}")
	private int id;
	@Value("${voter.name}")
	private String name;
	@Value("${voter.age}")
	private int age;
	private Date verfiedOn;

	public CheckingVotingEligibility() {
		System.out.println("CheckingVotingEligibility-0-param");
	}

//init lifeCycle method
	@PostConstruct
	public void myinit() throws Exception {
		System.out.println("Checking votingElgibilty.myinit()");
		// initialize the left over proprties that had not partcipated in the injections
		verfiedOn = new Date(age);
		// validation logics
		if (name == null || age <= 0)
			throw new IllegalAccessException("send corrent values to name,age propernumeric value");
	}

//b.method
	public String checkElgibility() {
		System.out.println("CheckingVotingEligibility.checkElgibility()");
		if (age < 18)
			return "Your not Elgiable for voting" + name;
		else
			return "Your  Elgiable for voting" + name;
	}

//preDestory//Destory life cycle method
	@PreDestroy
	public void myDestroy() {
		System.out.println("checking voting Elgibility");
		name = null;
		age = 0;
		verfiedOn = null;
		id = 0;

	}
}
