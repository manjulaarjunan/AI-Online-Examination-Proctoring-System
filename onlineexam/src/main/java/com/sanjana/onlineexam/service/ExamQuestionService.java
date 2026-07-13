package com.sanjana.onlineexam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Exam;
import com.sanjana.onlineexam.entity.Question;
import com.sanjana.onlineexam.repository.ExamRepository;
import com.sanjana.onlineexam.repository.QuestionRepository;

@Service
public class ExamQuestionService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public Exam getExam(Long id) {
        return examRepository.findById(id).orElseThrow();
    }

    public void assignQuestions(Long examId, List<Long> questionIds) {

        Exam exam = examRepository.findById(examId).orElseThrow();

        List<Question> questions = questionRepository.findAllById(questionIds);

        exam.setQuestions(questions);

        examRepository.save(exam);

    }

}