package com.testapp.quizapp.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "questions") 
public class Question {
    @Id
        private Integer id;
        private String pregunta;
        private String opcion1;
        private String opcion2;
        private String opcion3;
        private String respuesta;
        private String categoria;
        private String dificultad;    

    public String category() {
        return categoria; 
    }

}