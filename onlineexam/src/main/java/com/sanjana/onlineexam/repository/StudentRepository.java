package com.sanjana.onlineexam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.sanjana.onlineexam.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	 List<Student> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
	            String name,
	            String email);
	  Student findByEmail(String email);
	  Student findByEmailAndPassword(
		        String email,
		        String password
		);
	 
	
}