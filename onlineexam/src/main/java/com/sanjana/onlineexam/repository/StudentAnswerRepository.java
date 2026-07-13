package com.sanjana.onlineexam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sanjana.onlineexam.entity.StudentAnswer;

public interface StudentAnswerRepository
extends JpaRepository<StudentAnswer,Long>{

}