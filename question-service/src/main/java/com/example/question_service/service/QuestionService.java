package com.example.question_service.service;


import com.example.question_service.dao.QuestionDao;
import com.example.question_service.model.Question;
import com.example.question_service.model.QuestionWrapper;
import com.example.question_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestion(){
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getAllByCategory(String category){
        try {
            return new ResponseEntity<>(questionDao.findAllByCategory(category), HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> add(Question question){
        questionDao.save(question);
        return new ResponseEntity<>( "sucess",HttpStatus.CREATED);
    }

    public ResponseEntity<List<Integer>> getQuizeQuestion(String category, Integer numQ) {
      List<Integer> questions = questionDao.findRandomQuestionByCategory(category,numQ);

      return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
       List<QuestionWrapper> wrappers = new ArrayList<>();

       List<Question> questions = new ArrayList<>();

       for(Integer id:questionIds){
           questions.add(questionDao.findById(id).get());
       }

       for(Question question:questions){
           QuestionWrapper wrapper = new QuestionWrapper();
           wrapper.setId(question.getId());
           wrapper.setQuestionTitle(question.getQuestionTitle());
           wrapper.setOption1(question.getOption1());
           wrapper.setOption2(question.getOption2());
           wrapper.setOption3(question.getOption3());
           wrapper.setOption4(question.getOption4());
           wrappers.add(wrapper);
       }

       return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right = 0;

        for(Response response:responses){
            Question question = questionDao.findById(response.getId()).get();
            if(response.getResponse().equals(question.getRightAnswer())){
                right++;
            }
        }

        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
