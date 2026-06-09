package com.nit.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
@Entity
@Table(name="EMPLOYEE_JPA")
@Data
@AllArgsConstructor
public class Employee {
	@Id
	@Column(name="EID")
	@SequenceGenerator(name="gen1",sequenceName="EID",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	
	private Integer id;
	
	
	@NonNull
	@Column(name="ENAME")
	private String name;
	
	@NonNull
	@Column(name="E_Sal")
	private double salary;
	
	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
