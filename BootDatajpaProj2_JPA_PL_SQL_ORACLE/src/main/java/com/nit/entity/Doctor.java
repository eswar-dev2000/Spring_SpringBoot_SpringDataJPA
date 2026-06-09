package com.nit.entity;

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
import lombok.RequiredArgsConstructor;
@Entity
@Data
@Table
@AllArgsConstructor
@RequiredArgsConstructor

public class Doctor {
	@Id
	@SequenceGenerator(name="gen1",sequenceName="DOC_ID",initialValue=1,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	@Column(name="DOC_ID")
	private Integer docid;
	@Column(name="DOC_NAME")
	private String docname;
	@Column(name="Specialization")
	private String specialization;
	@Column(name="INCOME")
	private Double income;
	

}
