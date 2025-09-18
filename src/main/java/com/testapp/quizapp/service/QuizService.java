package com.testapp.quizapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.testapp.quizapp.repository.QuizDao;


@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;

    


}
