package com.sanjana.onlineexam.service;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.ProctoringLog;
import com.sanjana.onlineexam.repository.ProctoringLogRepository;


@Service
public class ProctoringService {


@Autowired
private ProctoringLogRepository repository;


public ProctoringLog saveLog(ProctoringLog log){

    log.setTime(LocalDateTime.now());

    return repository.save(log);

}


// Admin View Logs

public List<ProctoringLog> getAllLogs(){

    return repository.findAll();

}


}