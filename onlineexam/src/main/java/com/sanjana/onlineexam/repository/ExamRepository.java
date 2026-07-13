package com.sanjana.onlineexam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.onlineexam.entity.Exam;

public interface ExamRepository extends JpaRepository<Exam, Long> {

    List<Exam> findByExamNameContainingIgnoreCase(String examName);
    List<Exam> findByStatus(String status);
    long countByStatus(String status);
    List<Exam> findByStatusAndIdNotIn(String status, List<Long> ids);
    
}