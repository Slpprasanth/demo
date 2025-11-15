package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {
	@Autowired
	private StudentService connect;
	
	@GetMapping
	public List<Student> getData(){
		return connect.getStudentDetails();
	}
	
	@PostMapping
	public Student postData(@RequestBody Student stu) {
		return connect.addStudentData(stu);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handle(Exception e) {
	    return ResponseEntity.badRequest().body(e.getMessage());
	}
	
}
