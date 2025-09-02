package com.adviteey.testbench.features.contests.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adviteey.testbench.features.auth.model.Users;
import com.adviteey.testbench.features.auth.repository.UserRepository;
import com.adviteey.testbench.features.contests.dto.ContestResultDTO;
import com.adviteey.testbench.features.contests.dto.ContestResultMapper;
import com.adviteey.testbench.features.contests.dto.SubmitResultRequest;
import com.adviteey.testbench.features.contests.model.ContestResult;
import com.adviteey.testbench.features.contests.repository.ResultRepository;

@RestController
@RequestMapping("/contestResult")
public class ResultController {
    @Autowired
    private ResultRepository resultRepo;

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/submit")
    public ResponseEntity<String> submitScore(@RequestBody SubmitResultRequest req) {
        Optional<Users> userOptional = userRepo.findById(req.getUserId());
        if (userOptional.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid user ID");
        }

        ContestResult result = new ContestResult();
        result.setUser(userOptional.get());
        result.setScore(req.getScore());
        result.setContestId(req.getContestId()); // Make sure this field exists
        result.setSubmittedAt(LocalDateTime.now());

        resultRepo.save(result);
        return ResponseEntity.ok("Score submitted");
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ContestResultDTO>> getResultsByUser(@PathVariable Long userId) {
        List<ContestResult> results = resultRepo.findByUserId(userId);

        List<ContestResultDTO> dtoList = results.stream()
                .map(ContestResultMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/contest/{contestId}")
    public ResponseEntity<List<ContestResultDTO>> getResultsByContest(@PathVariable Long contestId) {
        List<ContestResult> results = resultRepo.findByContestId(contestId);

        List<ContestResultDTO> dtoList = results.stream()
                .map(ContestResultMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/user/{userId}/contest/{contestId}")
    public ResponseEntity<List<ContestResultDTO>> getUserResultInContest(@PathVariable Long userId,
            @PathVariable Long contestId) {
        List<ContestResult> results = resultRepo.findByUserIdAndContestId(userId, contestId);

        if (results == null) {
            return ResponseEntity.notFound().build();
        }

        List<ContestResultDTO> dtoList = results.stream()
                .map(ContestResultMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtoList);
    }

    @GetMapping("/leaderboard/{contestId}")
    public ResponseEntity<List<ContestResultDTO>> getLeaderboard(@PathVariable Long contestId) {
        List<ContestResult> topResults = resultRepo.findByContestIdOrderByScoreDesc(contestId);

        List<ContestResultDTO> dtoList = topResults.stream()
                .map(ContestResultMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtoList);
    }

}

