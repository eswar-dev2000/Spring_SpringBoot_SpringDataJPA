package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Vehicle;

@SpringBootApplication
public class BootProj02VechileProjectApplication {

	public static void main(String[] args) {
		//creating IOC Container
		ApplicationContext ctx=SpringApplication.run(BootProj02VechileProjectApplication.class, args);
		//get Access to target spring bean classobject
		Vehicle vehicle=ctx.getBean("vehicle",Vehicle.class);
		//invoke the method
		vehicle.journey("Hyd", "Goa");
		//close the container
		((ConfigurableApplicationContext) ctx).close();
	}

}
/*In above program thry are 3 major case is there 
Case 1:-we run without @primary and @qualifer we got ambiquit problem..
Case 2:-To solve that ambigity problem mention @primary 
Case 3:-@primary is the least priorty when compare to @Qualifer  if both are in same program so @Qualifyer with except ....*/
