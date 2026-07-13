package com.sanjana.onlineexam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sanjana.onlineexam.entity.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
	 List<Result> findByStudentId(Long studentId);
	
	    List<Result> findByExamId(Long examId);
	    long countByStudentId(Long studentId);

	    long countByStudentIdAndStatus(Long studentId, String status);
	    boolean existsByStudentIdAndExamId(Long studentId, Long examId);

	    @Query("SELECT r.examId FROM Result r WHERE r.studentId = :studentId")
	    List<Long> findCompletedExamIds(@Param("studentId") Long studentId);
	    long count();
	    long countByStatus(String status);
	    @Query("SELECT AVG(r.percentage) FROM Result r")
	    Double getAveragePercentage();
	    

}