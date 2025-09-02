package com.adviteey.testbench.features.contests.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adviteey.testbench.features.contests.dto.CodingContestWrapper;
import com.adviteey.testbench.features.contests.model.CodingContest;
import com.adviteey.testbench.features.contests.service.CodingContestService;

@RestController
@RequestMapping("/codingContest")
public class CodingContestController {

    @Autowired
    private CodingContestService codingContestService;

    @PostMapping("/create")
    public ResponseEntity<String> createCodingContest(@RequestBody CodingContestWrapper request) {
        return codingContestService.createCodingContest(
                request.getTitle(),
                request.getDuration(),
                request.getStartTime(),
                request.getQuestionIds());
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<CodingContestWrapper>> getAllCodingContests() {
        return codingContestService.getAllCodingContests();
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<CodingContest> getCodingContestById(@PathVariable Integer id) {
        return codingContestService.getCodingContestById(id);
    }
}
