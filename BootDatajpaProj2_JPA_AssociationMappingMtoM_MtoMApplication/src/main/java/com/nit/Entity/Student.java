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
@Setter
@Getter
@RequiredArgsConstructor
@Table(name="MTOM_STUDENT")

public class Student {
	@Id
	@SequenceGenerator(name="gen2",sequenceName = "SID_SEQ",initialValue = 1001,allocationSize = 1)
	@GeneratedValue(generator = "gen2",strategy = GenerationType.SEQUENCE)
	private Integer sid;
	@NonNull
	private String sname;
	@NonNull
	private String saddrs;
	@NonNull
	private String collage;
	@ManyToMany(targetEntity = Faculty.class,cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	@JoinTable(joinColumns = @JoinColumn(name="Student_id",referencedColumnName = "sid")
	,inverseJoinColumns = @JoinColumn(name="Faculty_id",referencedColumnName = "fid"))
	private Set<Faculty> facultyinfo=new HashSet<>();
	
	
	public Student() {
		System.out.println("Student::0-param Constractor");
	}


	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", saddrs=" + saddrs + ", collage=" + collage + "]";
	}
	
	
	

}
