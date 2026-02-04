package com.example.quize_service.service;


import com.example.quize_service.Feign.QuizFeign;
import com.example.quize_service.dao.QuizeDao;
import com.example.quize_service.model.QuestionWrapper;
import com.example.quize_service.model.Quize;
import com.example.quize_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizeService {

    @Autowired
    QuizeDao quizeDao;

    @Autowired
    QuizFeign quizFeign;

//    @Autowired
//    QuestionDao questionDao;

    public ResponseEntity<String> create(String category, int numQ, String title) {
        List<Integer> questions = quizFeign.getQuizeQuestion(category,numQ).getBody();
       Quize quize = new Quize();
        quize.setTitle(title);
        quize.setQuestions(questions);
//
        quizeDao.save(quize);

        return new ResponseEntity<>("Successfully saved", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizeQuestion(Integer id) {
       Optional<Quize> quize =  quizeDao.findById(id);
      List<Integer> questionIds= quize.get().getQuestions();
      ResponseEntity<List<QuestionWrapper>> questions = quizFeign.getQuestionFromId(questionIds);

        return questions;
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response) {
      ResponseEntity<Integer> score = quizFeign.getScore(response);

        return score;
    }
}
