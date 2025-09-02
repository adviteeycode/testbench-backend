package com.adviteey.testbench.features.solutions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adviteey.testbench.features.solutions.dto.CodeSubmitRequest;
import com.adviteey.testbench.features.solutions.dto.CompilerResponse;
import com.adviteey.testbench.features.solutions.service.CodeService;

@RestController
@RequestMapping("/code")
public class CodeController {
    @Autowired
    CodeService service = new CodeService();
    @PostMapping("/submit")
    public ResponseEntity<CompilerResponse> submitToJudge0(@RequestBody CodeSubmitRequest request) {
        return service.submitToJudge0(request);
    }

}
