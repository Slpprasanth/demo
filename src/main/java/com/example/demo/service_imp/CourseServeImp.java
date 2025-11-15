package com.example.demo.service_imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Courses;
import com.example.demo.repository.CorseRepo;
import com.example.demo.service.CourseService;

@Service
public class CourseServeImp implements CourseService{
	
	@Autowired
	private CorseRepo course;

	@Override
	public List<Courses> getCourses() {
		// TODO Auto-generated method stub
		return course.findAll();
	}

	@Override
	public Courses addCourse(Courses cu) {
		// TODO Auto-generated method stub
		return course.save(cu);
	}

}
