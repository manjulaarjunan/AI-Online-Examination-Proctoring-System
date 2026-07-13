package com.sanjana.onlineexam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.dto.DashboardResponse;
import com.sanjana.onlineexam.repository.ExamRepository;
import com.sanjana.onlineexam.repository.QuestionRepository;
import com.sanjana.onlineexam.repository.ResultRepository;
import com.sanjana.onlineexam.repository.StudentRepository;
import com.sanjana.onlineexam.repository.SubjectRepository;

@Service
public class DashboardService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private ExamRepository examRepository;
    @Autowired
    private ResultRepository resultRepository;
   

    public DashboardResponse getDashboard(){

        DashboardResponse response = new DashboardResponse();

        response.setTotalStudents(studentRepository.count());

        response.setTotalSubjects(subjectRepository.count());

        response.setTotalQuestions(questionRepository.count());

        response.setTotalExams(examRepository.count());
        response.setResultCount(resultRepository.count());
        response.setPassCount(resultRepository.countByStatus("PASS"));

        response.setFailCount(resultRepository.countByStatus("FAIL"));
        Double avg = resultRepository.getAveragePercentage();

        if (avg == null) {
            avg = 0.0;
        }

        response.setAverageScore(avg);

        return response;
    }
}