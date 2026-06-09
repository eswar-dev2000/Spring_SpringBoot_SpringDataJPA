package com.nit.beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("ddtc")
@Lazy(true)
public class DTDC implements ICourier{
	public DTDC(){
		System.out.println("DTDC.DTDC()::0-param constractor");
	}

	@Override
	public String deliver(int oid) {
		// TODO Auto-generated method stub
		return "DTDC courier is ready to delivery "+oid+"order number products";
	}

}
