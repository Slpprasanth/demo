package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Courses;

public interface CorseRepo extends JpaRepository<Courses, Long>{

}
