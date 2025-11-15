package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.StudentFamily;
import com.example.demo.service.StudentFamilyService;

@RestController
@RequestMapping("/api/family")
public class StudentFamilyController {
	
	@Autowired
	private StudentFamilyService serve;
	
	@GetMapping
	public List<StudentFamily> getfamily(){
		return serve.getFamilyData();
	}
	
	@PostMapping
	public StudentFamily postFamily(@RequestBody StudentFamily stu) {
		return serve.addFamilyDetails(stu);
	}

}
