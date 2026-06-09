package com.nit.entiy;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
public class EmployeeCollection implements Serializable{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer eid;
	@NonNull
	@Column(length=30)
	private String ename;
	@NonNull
	@Column(length=30)
	private String eAddrs;
	@ElementCollection
	@Column(name="FRIEND_NAME")
	@NonNull
	private List<String> friends;
	@ElementCollection
	@Column(name="Phone_Numbers")
	@NonNull
	private Set<Long> phones;
	@ElementCollection
	@Column(name="ID_VALUE")
	@NonNull
	private Map<String,String> idDetails;
	

}
