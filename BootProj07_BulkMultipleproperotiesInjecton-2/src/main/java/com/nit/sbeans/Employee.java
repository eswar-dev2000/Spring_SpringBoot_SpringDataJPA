package com.nit.sbeans;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("employee")
@Data
@ConfigurationProperties("org.nit")
public class Employee {
	// simple properoties
	private int eno;
	private String ename;
//Array Type
	private String[] favCol;
//collection type
	private List<String> nickNames;
	private Set<String> phoneNumbers;
	//private Map<String, Object> idDetails;
//Has-A property
	private Company company;
}
