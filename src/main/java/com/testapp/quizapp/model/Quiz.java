package com.testapp.quizapp.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

import java.util.List;

@Data
@Document(collection = "quizes") 
public class Quiz {
    @Id
    private Integer Id;
    private String title;

    
    private List<Question> questions;

}
