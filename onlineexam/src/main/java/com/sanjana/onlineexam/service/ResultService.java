package com.sanjana.onlineexam.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Exam;
import com.sanjana.onlineexam.entity.Question;
import com.sanjana.onlineexam.entity.Result;
import com.sanjana.onlineexam.repository.ExamRepository;
import com.sanjana.onlineexam.repository.ResultRepository;

@Service
public class ResultService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private ResultRepository resultRepository;
    

    public Result submitExam(Long studentId,
                             Long examId,
                             Map<Long, String> answers) {
    	if(resultRepository.existsByStudentIdAndExamId(studentId, examId)){

    	    throw new RuntimeException("You have already completed this exam.");

    	}

        Exam exam = examRepository.findById(examId).orElseThrow();

        int correct = 0;
        int wrong = 0;
        int obtainedMarks = 0;

        for (Question question : exam.getQuestions()) {

        	String selectedAnswer =
        			answers.getOrDefault(question.getId(), "");

            if (selectedAnswer != null &&
                selectedAnswer.equals(question.getCorrectAnswer())) {

                correct++;
                obtainedMarks += question.getMarks();

            } else {

                wrong++;

            }
        }

        Result result = new Result();

        result.setStudentId(studentId);
        result.setExamId(examId);
        result.setTotalQuestions(exam.getQuestions().size());
        result.setCorrectAnswers(correct);
        result.setWrongAnswers(wrong);
        result.setObtainedMarks(obtainedMarks);
        result.setTotalMarks(exam.getTotalMarks());
        double percentage = 0;

        if(exam.getTotalMarks() > 0){

            percentage =
            ((double) obtainedMarks / exam.getTotalMarks()) * 100;

        }
        result.setPercentage(percentage);

        if (percentage >= 40) {

            result.setStatus("PASS");

        } else {

            result.setStatus("FAIL");

        }

        return resultRepository.save(result);

    }
    public Result getResult(Long id) {

        return resultRepository.findById(id).orElseThrow();

    }
    public List<Result> getAllResults() {

        return resultRepository.findAll();

    }

    public List<Result> searchByStudent(Long studentId) {

        return resultRepository.findByStudentId(studentId);

    }

    public List<Result> searchByExam(Long examId) {

        return resultRepository.findByExamId(examId);

    }
    public List<Result> getStudentResults(Long studentId) {

        return resultRepository.findByStudentId(studentId);

    }
    public Long getCompletedExamCount(Long studentId) {

        return resultRepository.countByStudentId(studentId);

    }

    public Long getResultCount(Long studentId) {

        return resultRepository.countByStudentId(studentId);

    }

}