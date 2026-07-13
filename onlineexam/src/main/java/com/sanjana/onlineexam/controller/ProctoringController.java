package com.sanjana.onlineexam.controller;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sanjana.onlineexam.entity.ProctoringLog;
import com.sanjana.onlineexam.service.ProctoringService;


@RestController
@RequestMapping("/api/proctor")
public class ProctoringController {


    @Autowired
    private ProctoringService service;


    @PostMapping("/log")
    public ProctoringLog saveLog(
            @RequestBody ProctoringLog log){


        return service.saveLog(log);


    }
    @GetMapping("/logs")
    public List<ProctoringLog> getLogs(){

        return service.getAllLogs();

    }

}