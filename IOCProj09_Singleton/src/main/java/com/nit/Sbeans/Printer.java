package com.nit.Sbeans;

public class Printer {
	private static Printer copy;
	//private constructor
	private Printer() {
		System.out.println("Printer::0-param constructor");
	}
//static factor methods having singleton methods
	public static Printer getInstance() {
		if(copy==null)
			copy=new Printer();
		return copy;
	}
	
	//b.logic methods
	public void printmessage(String msg) {
		System.out.println(msg);
	}

}
