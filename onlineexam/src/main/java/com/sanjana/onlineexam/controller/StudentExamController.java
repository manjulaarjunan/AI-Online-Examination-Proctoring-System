package com.sanjana.onlineexam.controller;


import java.util.List;
import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.sanjana.onlineexam.entity.Exam;
import com.sanjana.onlineexam.entity.Question;
import com.sanjana.onlineexam.entity.Result;
import com.sanjana.onlineexam.service.ResultService;
import com.sanjana.onlineexam.service.StudentExamService;


import jakarta.servlet.http.HttpSession;


@RestController
public class StudentExamController {


    @Autowired
    private StudentExamService studentExamService;


    @Autowired
    private ResultService resultService;


    
    @GetMapping("/api/student/exams")
    public List<Exam> getAvailableExams(
            HttpSession session) {


    Long studentId =
    (Long)session.getAttribute("studentId");


    return studentExamService
    .getAvailableExams(studentId);


    }


    @GetMapping("/api/student/exam-count")
    public Long getAvailableExamCount(
            HttpSession session) {


        Long studentId =
        (Long) session.getAttribute("studentId");


        return studentExamService
                .getAvailableExamCount(studentId);

    }


    @GetMapping("/api/student/exams/{id}/questions")
    public List<Question> getQuestions(
            @PathVariable Long id) {


        return studentExamService.getQuestionsByExam(id);


    }



    // Submit Exam with logged student

    @PostMapping("/api/student/submit/{examId}")
    public Result submitExam(
            @PathVariable Long examId,
            @RequestBody Map<Long,String> answers,
            HttpSession session) {


        Long studentId =
        (Long) session.getAttribute("studentId");
       
        System.out.println(
        "LOGIN STUDENT ID = " + studentId
        );


        if(studentId == null){

            studentId = 1L; // testing only

        }


        return resultService.submitExam(
                studentId,
                examId,
                answers
        );

    }

    @GetMapping("/api/student/result/{id}")
    public Result getResult(
            @PathVariable Long id){


        return resultService.getResult(id);


    }



    @GetMapping("/api/student/my-results")
    public List<Result> getStudentResults(
            HttpSession session) {


        Long studentId =
        (Long) session.getAttribute("studentId");


        return resultService
        .getStudentResults(studentId);


    }



    @GetMapping("/api/student/completed-count")
    public Long completedCount(
            HttpSession session) {


        Long studentId =
        (Long) session.getAttribute("studentId");


        return resultService
        .getCompletedExamCount(studentId);


    }



    @GetMapping("/api/student/result-count")
    public Long resultCount(
            HttpSession session) {


        Long studentId =
        (Long) session.getAttribute("studentId");


        return resultService
        .getResultCount(studentId);


    }


}