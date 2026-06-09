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
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Student_JPA")
@Data
@RequiredArgsConstructor
@AllArgsConstructor

@NoArgsConstructor
public class Student {
	@SequenceGenerator(name="gen1",sequenceName="SID",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	
	@Id
	@Column(name="SID")
	private Integer sId;
	
	@NonNull
	@Column(name="S_NAME")
	private String sName;
	@NonNull
	@Column(name="COURSE")
	private String course;
	@NonNull
	@Column(name="FEE")
	private Double fee;
	

}
