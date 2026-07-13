package com.sanjana.onlineexam.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanjana.onlineexam.dto.loginrequest;
import com.sanjana.onlineexam.service.adminservice;

@RestController
@RequestMapping("/api/admin")
public class admincontroller {

    @Autowired
    private adminservice adminService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody loginrequest request) {

        boolean success = adminService.login(
                request.getUsername(),
                request.getPassword());

        return Map.of("success", success);
    }
}