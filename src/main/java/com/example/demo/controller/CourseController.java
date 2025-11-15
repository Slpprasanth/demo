package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Courses;
import com.example.demo.service.CourseService;

@RestController
@RequestMapping("/api/course")
public class CourseController {
	
	@Autowired
	private CourseService serves;
	
	@GetMapping
	private List<Courses> getAllCourses(){
		return serves.getCourses();
	}
	
	@PostMapping
	public Courses addCourses(@RequestBody Courses cou) {
		return serves.addCourse(cou);
	}
	
	
}
