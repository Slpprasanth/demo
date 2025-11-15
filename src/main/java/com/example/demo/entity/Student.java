package com.example.demo.entity;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="student_details")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter


public class Student {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private long studentId;
	
	private String studentName;
	private int studentAge;
	
	@OneToOne(mappedBy="student",cascade=CascadeType.ALL)
	@JsonManagedReference
	private StudentFamily family;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="school_id")
//	@JsonBackReference
	private School sch;
	
	@ManyToMany(cascade=CascadeType.ALL)
	@JoinTable(
			name="student_course",
			joinColumns=@JoinColumn(name="stu_id"),
			inverseJoinColumns = @JoinColumn(name="course_id")
	)
	@JsonIgnore
	private Set<Courses> courses;

}
