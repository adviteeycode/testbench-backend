package com.adviteey.testbench.features.testcases.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.adviteey.testbench.features.testcases.model.Testcase;
import com.adviteey.testbench.features.testcases.repository.TestcaseRepository;

@Service
public class TestcaseService {
    @Autowired
    private TestcaseRepository testcaseRepository;

    public ResponseEntity<String> submitTestcase(Testcase testcase) {
        try{
            testcaseRepository.save(testcase);
            return ResponseEntity.ok("TestCase submitted successfully");
        }catch (Exception e) {
            return ResponseEntity.badRequest().body("Error submitting TestCase: " + e.getMessage());
        }
    }
    
}
