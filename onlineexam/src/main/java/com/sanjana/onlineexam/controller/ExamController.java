package com.sanjana.onlineexam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sanjana.onlineexam.entity.Exam;
import com.sanjana.onlineexam.service.ExamService;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

    @Autowired
    private ExamService examService;

    // Add Exam
    @PostMapping
    public Exam addExam(@RequestBody Exam exam) {
        return examService.saveExam(exam);
    }

    // View All Exams
    @GetMapping
    public List<Exam> getAllExams() {
        return examService.getAllExams();
    }

    // View One Exam
    @GetMapping("/{id}")
    public Exam getExamById(@PathVariable Long id) {
        return examService.getExamById(id);
    }

    // Delete Exam
    @DeleteMapping("/{id}")
    public String deleteExam(@PathVariable Long id) {
        examService.deleteExam(id);
        return "Exam Deleted Successfully";
    }

    // Search Exam
    @GetMapping("/search")
    public List<Exam> searchExam(@RequestParam String keyword) {
        return examService.searchExam(keyword);
    }
    

    @PutMapping("/{id}")
    public Exam updateExam(@PathVariable Long id,
                           @RequestBody Exam exam) {
        return examService.updateExam(id, exam);
    }
}