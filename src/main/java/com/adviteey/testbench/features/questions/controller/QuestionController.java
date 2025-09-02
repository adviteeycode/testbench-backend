package com.adviteey.testbench.features.questions.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adviteey.testbench.features.questions.dto.QuestionRequest;
import com.adviteey.testbench.features.questions.model.Question;
import com.adviteey.testbench.features.questions.service.QuestionService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/question")
public class QuestionController {
    
    @Autowired
    private QuestionService questionService;

    @PostMapping("/save")
    public ResponseEntity<String> saveQuestion(@RequestBody Question question){
        return questionService.saveQuestion(question);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<QuestionRequest>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

}
