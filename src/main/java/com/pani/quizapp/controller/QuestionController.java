package com.pani.quizapp.controller;

import com.pani.quizapp.model.Question;
import com.pani.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public  ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category){
        return  questionService.getQuestionByCategory(category);
    }

    @PostMapping("addquestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){

        return questionService.addQuestion(question);
    }

    @DeleteMapping("deletequestion/{id}")
    public String deleteQuestionByeId(@PathVariable Integer id){
        return questionService.deleteQuestionByeId(id);
    }

    @GetMapping("question/{id}")
    public Question getQustionById(@PathVariable Integer id){
        return questionService.getQustionById(id);
    }



}
