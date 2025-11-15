package com.example.demo.service_imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.StudentFamily;
import com.example.demo.repository.StudentFamilyRepo;
import com.example.demo.service.StudentFamilyService;

@Service
public class StudentFamImp implements StudentFamilyService{
	
	@Autowired
	private StudentFamilyRepo studentRepo;

	@Override
	public List<StudentFamily> getFamilyData() {
		// TODO Auto-generated method stub
		return studentRepo.findAll();
	}

	@Override
	public StudentFamily addFamilyDetails(StudentFamily family) {
		// TODO Auto-generated method stub
		return studentRepo.save(family);
	}

}
