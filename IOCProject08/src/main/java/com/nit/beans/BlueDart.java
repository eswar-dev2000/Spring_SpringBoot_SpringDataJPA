package com.nit.beans;

import org.springframework.stereotype.Component;

//dependent class-1
@Component("BDart")
public class BlueDart implements ICourior {
public BlueDart() {
	System.out.println("BlueDart.BlueDart()::0-param constractor");
}
	@Override
	public String deliver(int oid) {
		
		return "BDart courior is ready to delivery "+oid+" order number products";
	}

}
