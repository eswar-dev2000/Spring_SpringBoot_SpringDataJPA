package com.nit.enity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
public class Employee {
	@Id
	private Integer eNo;
	@NonNull
	private String eName;
	@NonNull
	private String desg;
	@NonNull
	private LocalDate lDate;
	@NonNull
	private LocalTime lTime;
	@NonNull
	private LocalDateTime doj;
	

}
