package com.adviteey.testbench.features.questions.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.adviteey.testbench.features.questions.dto.QuestionRequest;
import com.adviteey.testbench.features.questions.model.Question;
import com.adviteey.testbench.features.questions.repository.QuestionRepository;
import com.adviteey.testbench.features.testcases.model.Testcase;
import com.adviteey.testbench.features.testcases.repository.TestcaseRepository;

@Service
public class QuestionService {

    @Autowired
    private TestcaseRepository testcaseRepo;

    @Autowired
    private QuestionRepository questionRepository;

    public ResponseEntity<String> saveQuestion(Question question) {
        if (question.getTestcase() == null || question.getTestcase().getId() == null) {
            return ResponseEntity.badRequest().body("TestCase ID is required");
        }

        Optional<Testcase> testCase = testcaseRepo.findById(question.getTestcase().getId());
        if (testCase.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid TestCase ID");
        }

        question.setTestcase(testCase.get());
        questionRepository.save(question);
        return ResponseEntity.ok("Question submitted successfully");
    }

    public ResponseEntity<List<QuestionRequest>> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        List<QuestionRequest> questionRequests = questions.stream()
                .map(q -> {
                    QuestionRequest request = new QuestionRequest();
                    request.setId(q.getId());
                    request.setTitle(q.getTitle());
                    request.setExplaination(q.getExplaination());
                    request.setTopics(q.getTopics());
                    request.setDifficulty(q.getDifficulty());
                    request.setSolutionTemplate(q.getSolutionTemplate());
                    request.setConstraints(q.getConstraints());
                    request.setExampleInput1(q.getExampleInput1());
                    request.setExampleOutput1(q.getExampleOutput1());
                    request.setExampleInput2(q.getExampleInput2());
                    request.setExampleOutput2(q.getExampleOutput2());
                    request.setExampleInput3(q.getExampleInput3());
                    request.setExampleOutput3(q.getExampleOutput3());
                    return request;
                })
                .toList();
        return ResponseEntity.ok(questionRequests);
    }

    public ResponseEntity<Question> getQuestionById(Integer id) {
        Optional<Question> question = questionRepository.findById(id);
        if (question.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Question q = question.get();

        return ResponseEntity.ok(q);
    }

}
