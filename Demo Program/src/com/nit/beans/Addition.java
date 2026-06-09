package com.nit.beans;

public class Addition {
	int a;
	int b;
	public int c=a+b;
	public void add() {
		a=25;
		b=25;
		c=a+b;
		System.out.println(c);
	}
	public void sub() {
		a=25;
		b=25;
		
		c=a-b;
		System.out.println(c);
	}
	public void mul() {
		a=25;
		b=25;
		c=a*b;
	}

}
