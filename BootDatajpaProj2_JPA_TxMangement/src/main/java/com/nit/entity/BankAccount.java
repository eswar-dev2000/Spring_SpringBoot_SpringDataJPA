package com.nit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Version;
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
public class BankAccount {
	@Id
	@SequenceGenerator(name="gen1",initialValue=100000000,allocationSize=1)
	@GeneratedValue(generator="gen1",strategy=GenerationType.SEQUENCE)
	@Column(length=25)
	private Long accNo;
	@Column(length=25)
	@NonNull
	private String holderName;
	@Column(length=25)
	@NonNull
	private String addrs;
	@Column(length=25)
	@NonNull
	private Double balance;
	@Version
	@Column
	private Integer updationCount;
	@CreationTimestamp
	@Column(insertable=true,updatable=false)
	private LocalDateTime creationTime;
	@UpdateTimestamp
	@Column(insertable=false,updatable=true)
	private LocalDateTime lastAccessTime;
	@Column(length=25)
	private String createdBy;
	@Column(length=25)
	private String updatedBy;
	@Column(length=25)
	private String active_SW="active";
	

}
