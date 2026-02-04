package com.example.quize_service.controller;


import com.example.quize_service.model.QuestionWrapper;
import com.example.quize_service.model.QuizDto;
import com.example.quize_service.model.Response;
import com.example.quize_service.service.QuizeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quize")
public class QuizeContoller {

    @Autowired
    private QuizeService quizeService;

    @PostMapping("create")
    public ResponseEntity<String> create(@RequestBody QuizDto quizDto){
        return quizeService.create(quizDto.getCategory(),quizDto.getNumQ(),quizDto.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizeQuestion(@PathVariable Integer id){
        return quizeService.getQuizeQuestion(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuize(@PathVariable Integer id, @RequestBody List<Response> response){
        return quizeService.calculateResult(id, response);
    }
}
