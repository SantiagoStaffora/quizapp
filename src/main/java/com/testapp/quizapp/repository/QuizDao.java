package com.testapp.quizapp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.testapp.quizapp.model.Quiz;


@Repository
public interface QuizDao extends MongoRepository<Quiz, Integer> {
    
}