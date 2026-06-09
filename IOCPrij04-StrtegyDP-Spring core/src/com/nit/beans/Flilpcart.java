package com.nit.beans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("fk")

public final class Flilpcart {
	@Autowired
	@Qualifier("ddtc")
	private ICourier courier;

	public Flilpcart() {
		System.out.println("Flilpcart.Flipcart()::0-param constractor");
	}

	public String shopping(String items[], double prices[]) {
		System.out.println("flilpcart.shopping()");
		double billamt = 0.0;
		for (double p : prices) {
			billamt = billamt + p;
		}
		int oid = new Random().nextInt(10000);
		String msg = courier.deliver(oid);
		return Arrays.toString(items) + "are shopped having bill amount::" + billamt + "---->" + msg;
	}
}
