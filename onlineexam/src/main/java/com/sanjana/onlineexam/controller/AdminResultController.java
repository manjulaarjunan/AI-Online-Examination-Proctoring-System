package com.sanjana.onlineexam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sanjana.onlineexam.entity.Result;
import com.sanjana.onlineexam.service.ResultService;

@RestController
@RequestMapping("/api/results")
public class AdminResultController {

    @Autowired
    private ResultService resultService;

    @GetMapping
    public List<Result> getAllResults() {

        return resultService.getAllResults();

    }

    @GetMapping("/student/{studentId}")
    public List<Result> searchStudent(@PathVariable Long studentId){

        return resultService.searchByStudent(studentId);

    }

    @GetMapping("/exam/{examId}")
    public List<Result> searchExam(@PathVariable Long examId){

        return resultService.searchByExam(examId);

    }

}