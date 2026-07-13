package com.sanjana.onlineexam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Exam;
import com.sanjana.onlineexam.entity.Question;
import com.sanjana.onlineexam.repository.ExamRepository;
import com.sanjana.onlineexam.repository.ResultRepository;

@Service
public class StudentExamService {

    @Autowired
    private ExamRepository examRepository;
    @Autowired
    private ResultRepository resultRepository;

    public List<Exam> getAvailableExams(Long studentId){


        List<Exam> exams =
        examRepository.findByStatus("ACTIVE");


        return exams.stream()

        .filter(exam ->

            !resultRepository
            .existsByStudentIdAndExamId(
                studentId,
                exam.getId()
            )

        )

        .toList();
    }
    public Long getAvailableExamCount(
            Long studentId){


        return (long)
        getAvailableExams(studentId)
        .size();


    }
    public List<Question> getQuestionsByExam(Long examId) {

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam Not Found"));

        return exam.getQuestions();

    }
   

    

}