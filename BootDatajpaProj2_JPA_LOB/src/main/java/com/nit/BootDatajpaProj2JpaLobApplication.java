package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.nit")
public class BootDatajpaProj2JpaLobApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootDatajpaProj2JpaLobApplication.class, args);
	}

}
