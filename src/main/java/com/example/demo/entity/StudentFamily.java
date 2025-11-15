package com.example.demo.entity;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="familydata")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter


public class StudentFamily {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long familyId;
	
	private String fatherName;
	private String MotherName;
	
	@OneToOne
	@JoinColumn(name="student_id")
	@JsonBackReference
	private Student student;
}
