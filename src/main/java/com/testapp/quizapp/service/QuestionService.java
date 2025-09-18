package com.testapp.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.testapp.quizapp.model.Question;
import com.testapp.quizapp.repository.QuestionDao;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public List<Question> getAllQuestions() {
       return questionDao.findAll();
        
    }


    public List<Question> getCategory(String category) {
        return questionDao.findByCategoria(category);
    }


    public String addQuestion(Question question) {
        questionDao.save(question);
        return "success";
    }

    public String deleteQuestion(Integer id) {
        questionDao.deleteById(id);
        return "success";
    }
}