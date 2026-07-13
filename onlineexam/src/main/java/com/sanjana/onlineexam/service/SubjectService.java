package com.sanjana.onlineexam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Subject;
import com.sanjana.onlineexam.repository.SubjectRepository;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public Subject saveSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id).orElse(null);
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }

    public List<Subject> searchSubjects(String keyword) {
        return subjectRepository.findBySubjectNameContainingIgnoreCase(keyword);
    }
    public Subject updateSubject(Long id, Subject subject) {

        Subject existingSubject = subjectRepository.findById(id).orElse(null);

        if (existingSubject != null) {

            existingSubject.setSubjectName(subject.getSubjectName());
            existingSubject.setSubjectCode(subject.getSubjectCode());
            existingSubject.setSemester(subject.getSemester());

            return subjectRepository.save(existingSubject);
        }

        return null;
    }
}