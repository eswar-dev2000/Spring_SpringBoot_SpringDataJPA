package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.ToString;

@Component("comp")
@Data
@ConfigurationProperties(prefix="org.nit")
@PropertySource("App.properties")
@ToString
public class Company {
	private String name;
	private String addrs;
	private long pincode;
	private long contact;
	@Value("${nit.size}")
    private int size;
    

}
