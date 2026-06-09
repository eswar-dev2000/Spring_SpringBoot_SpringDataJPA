package com.nit.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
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
@Table(name="MARRIAGE_SEEKER")

public class MarriageSeeker implements Serializable{
	@Id
	@Column
	private int id;
	@Column
	@NonNull
	private String name;
	@Column
	@NonNull
	private String addrs;
	@Column
	@NonNull
	private LocalDateTime dob;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	@NonNull
	private byte[] photo;
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	@NonNull
	private char[] biodata;
	@NonNull
	private boolean indian;
	
	
	
	
	


}
