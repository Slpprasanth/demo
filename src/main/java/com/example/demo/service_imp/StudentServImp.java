package com.example.demo.service_imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepo;
import com.example.demo.service.StudentService;

@Service
public class StudentServImp implements StudentService{
	
	@Autowired
	private StudentRepo studentSave;

	@Override
	public List<Student> getStudentDetails() {
		// TODO Auto-generated method stub
		return studentSave.findAll();
	}

	@Override
	public Student addStudentData(Student student) {
		// TODO Auto-generated method stub
		return studentSave.save(student);
	}

}
