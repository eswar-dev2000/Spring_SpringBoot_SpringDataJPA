package com.nit.main;

import com.nit.Sbeans.Printer;

public class Singleton {

	 static public void main(String[] doctor) {
		// get Printer class object
		Printer p1=Printer.getInstance();
		Printer p2=Printer.getInstance();
		System.out.println(p1.hashCode()+"   "+p2.hashCode());
		System.out.println(p1==p2);
	}

}
