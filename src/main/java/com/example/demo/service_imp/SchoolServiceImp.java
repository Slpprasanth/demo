package com.example.demo.service_imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.School;
import com.example.demo.repository.SchoolRepo;
import com.example.demo.service.SchoolService;

@Service
public class SchoolServiceImp implements SchoolService{
	@Autowired
	private SchoolRepo school;

	@Override
	public List<School> getSchool() {
		// TODO Auto-generated method stub
		return school.findAll();
	}

	@Override
	public School addSchool(School sch) {
		// TODO Auto-generated method stub
		return school.save(sch);
	}
	

}
