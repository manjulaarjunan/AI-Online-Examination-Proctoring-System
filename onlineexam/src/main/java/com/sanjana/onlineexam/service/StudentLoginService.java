package com.sanjana.onlineexam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Student;
import com.sanjana.onlineexam.repository.StudentRepository;

@Service
public class StudentLoginService {


    @Autowired
    private StudentRepository studentRepository;


    public Student login(String email,String password){


        return studentRepository
        .findByEmailAndPassword(
            email,
            password
        );


    }


}