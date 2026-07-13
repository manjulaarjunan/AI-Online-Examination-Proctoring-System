package com.sanjana.onlineexam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sanjana.onlineexam.entity.Question;
import com.sanjana.onlineexam.entity.Subject;
import com.sanjana.onlineexam.repository.QuestionRepository;
import com.sanjana.onlineexam.repository.SubjectRepository;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private SubjectRepository subjectRepository;

    // Add Question
    public Question saveQuestion(Question question) {

        Long subjectId = question.getSubject().getId();

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject Not Found"));

        question.setSubject(subject);

        return questionRepository.save(question);
    }


    public Question updateQuestion(Long id, Question question){

        Question existing = questionRepository.findById(id).orElse(null);

        if(existing != null){

            existing.setQuestion(question.getQuestion());
            existing.setOptionA(question.getOptionA());
            existing.setOptionB(question.getOptionB());
            existing.setOptionC(question.getOptionC());
            existing.setOptionD(question.getOptionD());
            existing.setCorrectAnswer(question.getCorrectAnswer());
            existing.setMarks(question.getMarks());
            existing.setDifficulty(question.getDifficulty());

            Subject subject = subjectRepository.findById(question.getSubject().getId())
                    .orElseThrow(() -> new RuntimeException("Subject Not Found"));

            existing.setSubject(subject);

            return questionRepository.save(existing);
        }

        return null;
    }

    // View All Questions
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // View One Question
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id).orElse(null);
    }

    // Delete Question
    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }

    // Search Question
    public List<Question> searchQuestions(String keyword) {
        return questionRepository.findByQuestionContainingIgnoreCase(keyword);
    }
}