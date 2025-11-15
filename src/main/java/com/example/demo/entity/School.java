package com.example.demo.entity;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="school_name")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class School {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long schoolId;
	
	private String schoolName;
	
	@OneToMany(mappedBy="sch", cascade=CascadeType.ALL)
	@JsonIgnore
//	@JsonManagedReferences
	private List<Student> studentData;

}
