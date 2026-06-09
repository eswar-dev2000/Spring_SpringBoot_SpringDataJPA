package com.nit.Entity;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "JPA_OTM_PHONE_NUMBER")
@Setter
@Getter
@AllArgsConstructor
//@RequiredArgsConstructor
public class PhoneNumber implements Serializable {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "REG_NO_SEQ", initialValue = 1000, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	private Integer regno;
	private Long mobno;
	private String provider;
	private String numberType;
	@ManyToOne(targetEntity = Person.class, cascade = CascadeType.ALL,fetch=FetchType.EAGER)
	@JoinColumn(name = "Person_ID", referencedColumnName = "PID")
	private Person personInfo;

	public PhoneNumber() {
		System.out.println("PhoneNumber.PhoneNumber()");
	}

	@Override
	public String toString() {
		return "PhoneNumber [regno=" + regno + ", mobno=" + mobno + ", provider=" + provider + ", numberType="
				+ numberType + "]";
	}

	public PhoneNumber(Long mobno, String provider, String numberType) {
		super();
		this.mobno = mobno;
		this.provider = provider;
		this.numberType = numberType;
	}

}
