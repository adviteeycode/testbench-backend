package com.adviteey.testbench.features.testcases.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adviteey.testbench.features.testcases.model.Testcase;
import com.adviteey.testbench.features.testcases.service.TestcaseService;

@RestController
@RequestMapping("/testcase")
public class TestcaseController {
    @Autowired
    private TestcaseService testcaseService;

    @PostMapping("/submit")
    public ResponseEntity<String> submitTestCase(@RequestBody Testcase testcase) {
        return testcaseService.submitTestcase(testcase);
    }
}
