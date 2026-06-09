package com.nit.Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "MTOM_FACULTY")
@Setter
@Getter
@RequiredArgsConstructor
public class Faculty {
	@Id
	@SequenceGenerator(name = "gen1", sequenceName = "FID_SEQ", initialValue = 101, allocationSize = 1)
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	private Integer fid;
	@NonNull
	private String fname;
	@NonNull
	private String faddrs;
	@ManyToMany(mappedBy = "facultyinfo", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private Set<Student> studentInfo=new HashSet<>();

	@Override
	public String toString() {
		return "Faculty [fid=" + fid + ", fname=" + fname + ", faddrs=" + faddrs + "]";
	}

	public Faculty() {
		System.out.println("Faculty::0-param constractor");
	}

}
