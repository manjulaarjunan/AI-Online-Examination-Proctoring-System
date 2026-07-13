package com.sanjana.onlineexam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.onlineexam.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    List<Subject> findBySubjectNameContainingIgnoreCase(String subjectName);

}