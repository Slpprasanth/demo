package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.StudentFamily;

public interface StudentFamilyRepo extends JpaRepository<StudentFamily, Long>{

}
