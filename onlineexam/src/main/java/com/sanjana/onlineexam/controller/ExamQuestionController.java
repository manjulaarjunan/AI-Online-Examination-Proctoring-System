package com.sanjana.onlineexam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sanjana.onlineexam.entity.Question;
import com.sanjana.onlineexam.service.ExamQuestionService;

@RestController
@RequestMapping("/api/exams")
public class ExamQuestionController {

    @Autowired
    private ExamQuestionService examQuestionService;

    @GetMapping("/questions")
    public List<Question> getQuestions() {

        return examQuestionService.getAllQuestions();

    }

    @PostMapping("/{id}/assign")
    public String assignQuestions(
            @PathVariable Long id,
            @RequestBody List<Long> questionIds){

        examQuestionService.assignQuestions(id, questionIds);

        return "Questions Assigned Successfully";

    }

}