package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.sbeans.Vehicle;

@SpringBootApplication
public class BootProj03VechileProject100LooslycoupulingApplication {

    public static void main(String[] args) {

        // start container
        ApplicationContext ctx =
            SpringApplication.run(BootProj03VechileProject100LooslycoupulingApplication.class, args);

        // get bean
        Vehicle v = ctx.getBean("vehicle", Vehicle.class);

        // call business method
        v.journey("hyd", "goa");
        ((ConfigurableApplicationContext) ctx).close();
    }
}
