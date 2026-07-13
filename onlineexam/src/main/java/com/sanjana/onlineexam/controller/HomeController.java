package com.sanjana.onlineexam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @GetMapping("/")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
    @GetMapping("/students")
    public String students() {
        return "student-list";
    }
    

    @GetMapping("/add-student")
    public String addStudent() {
        return "add-student";
    }
    @GetMapping("/edit-student")
    public String editStudent() {
        return "edit-student";
    }
    @GetMapping("/subjects")
    public String subjects() {
        return "subject-list";
    }

    @GetMapping("/add-subject")
    public String addSubject() {
        return "add-subject";
    }

    @GetMapping("/edit-subject")
    public String editSubject() {
        return "edit-subject";
    }
    @GetMapping("/questions")
    public String questions() {
        return "question-list";
    }

    @GetMapping("/add-question")
    public String addQuestion() {
        return "add-question";
    }

    @GetMapping("/edit-question")
    public String editQuestion() {
        return "edit-question";
    }
    @GetMapping("/exams")
    public String exams() {
        return "exam-list";
    }

    @GetMapping("/add-exam")
    public String addExam() {
        return "add-exam";
    }

    @GetMapping("/edit-exam")
    public String editExam() {
        return "edit-exam";
    }
    @GetMapping("/student-login")
    public String studentLogin(){

        return "student-login";

    }

    @GetMapping("/student-dashboard")
    public String studentDashboard(){

        return "student-dashboard";

    }
    @GetMapping("/available-exams")
    public String availableExams(){

        return "available-exams";

    }

   
    

    @GetMapping("/start-exam")
    public String startExam(){

        return "start-exam";

    }
    @GetMapping("/assign-questions")
    public String assignQuestions(){

        return "assign-questions";

    }
    @GetMapping("/result")
    public String result() {

        return "result";

    }
    @GetMapping("/results")
    public String results(){

        return "result-list";

    }
    @GetMapping("/student-results")
    public String studentResults() {

        return "student-results";

    }
    @GetMapping("/logs")
    public String logs(){

        return "proctoring-logs";

    }
    @GetMapping("/student-logout")
    public String studentLogout(
            HttpSession session){

        session.invalidate();

        return "redirect:/student-login";

    }
}