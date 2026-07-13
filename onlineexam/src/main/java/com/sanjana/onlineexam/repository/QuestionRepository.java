package com.sanjana.onlineexam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.onlineexam.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByQuestionContainingIgnoreCase(String keyword);

}