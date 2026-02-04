package com.example.question_service.controller;


import com.example.question_service.dao.QuestionDao;
import com.example.question_service.model.Question;
import com.example.question_service.model.QuestionWrapper;
import com.example.question_service.model.Response;
import com.example.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private QuestionDao questionDao;


    @GetMapping("Allquestions")
    public ResponseEntity<List<Question>> getAllQuestion(){
       return questionService.getAllQuestion();
    }

    @GetMapping("Categories/{category}")
    public ResponseEntity<List<Question>> getAllByCategory(@PathVariable String category){
        return questionService.getAllByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
      return questionService.add(question);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuizeQuestion(@RequestParam String category, @RequestParam Integer numQ){
        return questionService.getQuizeQuestion(category, numQ);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionIds){
        return questionService.getQuestionsFromId(questionIds);
    }


    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {
        return questionService.getScore(responses);
    }


}
