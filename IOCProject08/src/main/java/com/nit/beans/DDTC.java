package com.nit.beans;

import org.springframework.stereotype.Component;

//dependent class-2
@Component("Ddtc")
public class DDTC implements ICourior{
public DDTC() {
	System.out.println("DDTC.DDTC()::0-param constractor");
}
	@Override
	public String deliver(int oid) {
		// TODO Auto-generated method stub
		return "DDTC courior is ready to delivery "+oid+" order number products";
	}

}
