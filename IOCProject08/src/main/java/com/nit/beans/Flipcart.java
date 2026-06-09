package com.nit.beans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component("fk")
public class Flipcart {
	@Autowired
	@Qualifier("BDart")
	private ICourior icourior;
	public Flipcart() {
		System.out.println("Flipcart.Flipcart()::0-param constractor");
		
	}
	//b.logic
	public String shopping (String items[],double prices[]) {
		System.out.println("Flipcart.shopping()");
		double billamt=0.0;
		for (double p:prices) {
			billamt=billamt+p;
		}
		//generate order id randomly
		int oid=new Random().nextInt(10);
		//deliver the order using courior
		String msg=icourior.deliver(oid);
		return Arrays.toString(items)+"are shopped having bill amount ::"+billamt+"---->"+msg;
		
	}

}
