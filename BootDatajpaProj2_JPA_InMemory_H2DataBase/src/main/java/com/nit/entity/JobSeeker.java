package com.nit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
public class JobSeeker {
	@Id

	@Column( length=25)
	private Integer jsid;
	@Column(length=25)
	@NonNull
	private String jsName;
	@Column(length=25)
	@NonNull
	private String jsAddrs;
	@Column(length=25)
	@NonNull
	private String qlfy;
	@Column(length=25)
	@NonNull
	private Double salary;

}
