package com.sanjana.onlineexam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Exam;
import com.sanjana.onlineexam.entity.Subject;
import com.sanjana.onlineexam.repository.ExamRepository;
import com.sanjana.onlineexam.repository.SubjectRepository;

@Service
public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    // Add Exam
    public Exam saveExam(Exam exam) {

        Subject subject = subjectRepository.findById(exam.getSubject().getId())
                .orElseThrow(() -> new RuntimeException("Subject Not Found"));

        exam.setSubject(subject);

        return examRepository.save(exam);
    }

    // View All Exams
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    // View One Exam
    public Exam getExamById(Long id) {
        return examRepository.findById(id).orElse(null);
    }

    // Delete Exam
    public void deleteExam(Long id) {
        examRepository.deleteById(id);
    }

    // Search Exam
    public List<Exam> searchExam(String keyword) {
        return examRepository.findByExamNameContainingIgnoreCase(keyword);
    }
    public Exam updateExam(Long id, Exam exam) {

        Exam existingExam = examRepository.findById(id).orElse(null);

        if (existingExam != null) {

            existingExam.setExamName(exam.getExamName());
            existingExam.setExamCode(exam.getExamCode());
            existingExam.setDuration(exam.getDuration());
            existingExam.setTotalMarks(exam.getTotalMarks());
            existingExam.setExamDate(exam.getExamDate());
            existingExam.setStartTime(exam.getStartTime());
            existingExam.setEndTime(exam.getEndTime());
            existingExam.setStatus(exam.getStatus());

            Subject subject = subjectRepository.findById(exam.getSubject().getId())
                    .orElseThrow(() -> new RuntimeException("Subject Not Found"));

            existingExam.setSubject(subject);

            return examRepository.save(existingExam);
        }

        return null;
    }
   
}