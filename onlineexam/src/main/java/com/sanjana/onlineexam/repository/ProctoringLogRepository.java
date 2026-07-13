package com.sanjana.onlineexam.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.onlineexam.entity.ProctoringLog;


public interface ProctoringLogRepository
extends JpaRepository<ProctoringLog, Long> {


}