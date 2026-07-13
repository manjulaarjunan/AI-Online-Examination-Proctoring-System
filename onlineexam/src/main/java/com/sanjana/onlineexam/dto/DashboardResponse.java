package com.sanjana.onlineexam.dto;

public class DashboardResponse {

    private long totalStudents;
    private long totalSubjects;
    private long totalQuestions;
    private long totalExams;
    private Long resultCount;
    private Long passCount;

    private Long failCount;
    private Double averageScore;

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }
    public Long getPassCount() {
        return passCount;
    }

    public void setPassCount(Long passCount) {
        this.passCount = passCount;
    }

    public Long getFailCount() {
        return failCount;
    }

    public void setFailCount(Long failCount) {
        this.failCount = failCount;
    }
    public Long getResultCount() {
        return resultCount;
    }

    public void setResultCount(Long resultCount) {
        this.resultCount = resultCount;
    }
    public DashboardResponse() {
    }

    public DashboardResponse(long totalStudents, long totalSubjects,
                             long totalQuestions, long totalExams) {
        this.totalStudents = totalStudents;
        this.totalSubjects = totalSubjects;
        this.totalQuestions = totalQuestions;
        this.totalExams = totalExams;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public long getTotalSubjects() {
        return totalSubjects;
    }

    public void setTotalSubjects(long totalSubjects) {
        this.totalSubjects = totalSubjects;
    }

    public long getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(long totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public long getTotalExams() {
        return totalExams;
    }

    public void setTotalExams(long totalExams) {
        this.totalExams = totalExams;
    }
}
