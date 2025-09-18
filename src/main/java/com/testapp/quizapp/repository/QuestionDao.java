package com.testapp.quizapp.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.testapp.quizapp.model.Question;

@Repository
public interface QuestionDao extends MongoRepository<Question, Integer> {
    List<Question> findByCategoria(String category);
}