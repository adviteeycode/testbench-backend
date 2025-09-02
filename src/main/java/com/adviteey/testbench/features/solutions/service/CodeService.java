
package com.adviteey.testbench.features.solutions.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.adviteey.testbench.features.questions.model.Question;
import com.adviteey.testbench.features.questions.repository.QuestionRepository;
import com.adviteey.testbench.features.solutions.dto.CodeSubmitRequest;
import com.adviteey.testbench.features.solutions.dto.CompilerResponse;
import com.adviteey.testbench.features.testcases.model.Testcase;
import com.adviteey.testbench.features.testcases.repository.TestcaseRepository;

@Service
public class CodeService {

    @Autowired
    private TestcaseRepository testcaseRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public ResponseEntity<CompilerResponse> submitToJudge0(CodeSubmitRequest request) {
        String url = "https://judge0-ce.p.rapidapi.com/submissions?base64_encoded=false&wait=true";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-RapidAPI-Key", "060c034a86msh3e88fbbb9c0ad10p17ad16jsne18ffc22c01f");
        headers.set("X-RapidAPI-Host", "judge0-ce.p.rapidapi.com");

        try {
            Optional<Question> question = questionRepository.findById(request.getQuestion_id());
            if (question.isEmpty()) {
                CompilerResponse errorResponse = new CompilerResponse();
                errorResponse.setMessage("Question not found for ID: " + request.getQuestion_id());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }
            Optional<Testcase> testcase = testcaseRepository.findById(question.get().getTestcase().getId());
            if (testcase.isEmpty()) {
                CompilerResponse errorResponse = new CompilerResponse();
                errorResponse.setMessage("Testcase not found for ID: " + question.get().getTestcase().getId());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }

            String input = testcase.get().getDataType() + testcase.get().getPayload();
            String finalCode = request.getFinalCode(input, question.get().getExpectedOutput(),
                    question.get().getSolutionMethodName());
            HttpEntity<String> entity = new HttpEntity<>(finalCode, headers);
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<CompilerResponse> response = restTemplate.postForEntity(url, entity, CompilerResponse.class);
            return ResponseEntity.ok(response.getBody());

        } catch (Exception e) {
            CompilerResponse errorResponse = new CompilerResponse();
            errorResponse.setMessage("Error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
