package com.sanjana.onlineexam.controller;


import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import com.sanjana.onlineexam.dto.StudentLoginRequest;
import com.sanjana.onlineexam.entity.Student;
import com.sanjana.onlineexam.service.StudentLoginService;


import jakarta.servlet.http.HttpSession;


@RestController
@RequestMapping("/api/student")
public class StudentLoginController {


@Autowired
private StudentLoginService studentLoginService;


@PostMapping("/login")
public Map<String,Object> login(
        @RequestBody StudentLoginRequest request,
        HttpSession session){


    Student student =
    studentLoginService.login(
        request.getEmail(),
        request.getPassword()
    );


    if(student != null){


        session.setAttribute(
        "studentId",
        student.getId()
        );


        return Map.of(

            "success",true,

            "studentId",
            student.getId(),

            "name",
            student.getName()

        );


    }


    return Map.of(
        "success",
        false
    );


}


}