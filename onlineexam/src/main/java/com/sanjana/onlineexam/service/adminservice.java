package com.sanjana.onlineexam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.admin;
import com.sanjana.onlineexam.repository.adminrepository;

@Service
public class adminservice {

    @Autowired
    private adminrepository adminRepository;

    public boolean login(String username, String password) {

        Optional<admin> admin = adminRepository.findByUsername(username);

        if (admin.isPresent()) {
            return admin.get().getPassword().equals(password);
        }

        return false;
    }
}
