package com.sanjana.onlineexam.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="proctoring_logs")
public class ProctoringLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long studentId;


    private Long examId;


    private String activity;


    private LocalDateTime time;


    public Long getId() {
        return id;
    }


    public Long getStudentId() {
        return studentId;
    }


    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }


    public Long getExamId() {
        return examId;
    }


    public void setExamId(Long examId) {
        this.examId = examId;
    }


    public String getActivity() {
        return activity;
    }


    public void setActivity(String activity) {
        this.activity = activity;
    }


    public LocalDateTime getTime() {
        return time;
    }


    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}