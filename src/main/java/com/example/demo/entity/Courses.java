package com.example.demo.entity;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.*;

@Entity
@Table(name="course_data")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Courses {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long courseId;
	
	private String courseName;

	@ManyToMany(mappedBy="courses", cascade=CascadeType.ALL)
	@JsonIgnore
	private Set<Student> studentsCourse;
	
	
}
