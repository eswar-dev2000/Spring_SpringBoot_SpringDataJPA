package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("prn")
public class Printer {
	private static Printer Instance;//Has-
	
	//private constructor
	private Printer() {
		System.out.println("Printer.Printer()::0-param constructor");
	}
   //static factor method having singleton logic
	public static Printer getInstance() {
		if(Instance==null)
			Instance=new Printer();
		return Instance;
	}
	//b.methods
	public void printMessage() {
		System.out.println();
	}
}
