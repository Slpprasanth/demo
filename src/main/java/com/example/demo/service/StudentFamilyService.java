package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.StudentFamily;

public interface StudentFamilyService {
	
	public List<StudentFamily> getFamilyData();
	public StudentFamily addFamilyDetails(StudentFamily family);
}
