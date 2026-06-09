package com.nit.cfgs;

import org.springframework.context.annotation.Bean;

import com.nit.sbeans.Printer;

public class Appconfig {
public Appconfig() {
	System.out.println("Appconfig::0-param constructor");
}
@Bean(name="id")
@singleton
public Printer createprinter() {
	return Printer.getInstance();
}
@Bean(name="id1")
public Printer createprinter1() {
	return Printer.getInstance();
}
}
