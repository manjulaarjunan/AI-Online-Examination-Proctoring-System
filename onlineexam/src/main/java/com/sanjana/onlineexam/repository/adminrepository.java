package com.sanjana.onlineexam.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sanjana.onlineexam.entity.admin;

public interface adminrepository extends JpaRepository<admin, Long> {

    Optional<admin> findByUsername(String username);

}
