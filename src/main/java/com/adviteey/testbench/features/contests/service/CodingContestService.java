package com.adviteey.testbench.features.contests.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.adviteey.testbench.features.contests.dto.CodingContestWrapper;
import com.adviteey.testbench.features.contests.model.CodingContest;
import com.adviteey.testbench.features.contests.repository.CodingContestRepository;
import com.adviteey.testbench.features.questions.model.Question;
import com.adviteey.testbench.features.questions.service.QuestionService;

@Service
public class CodingContestService {

    @Autowired
    private CodingContestRepository codingContestRepository;

    @Autowired
    private QuestionService questionService;

    public ResponseEntity<String> createCodingContest(String title, int duration, String startTime,
            List<Integer> questionIds) {
        List<Question> questions = new ArrayList<>();
        try {
            for (Integer questionId : questionIds) {
                Question question = questionService.getQuestionById(questionId).getBody();
                if (question == null) {
                    return ResponseEntity.badRequest().body("Question with ID " + questionId + " not found.");
                }
                questions.add(question);
            }
            CodingContest codingContest = new CodingContest();
            codingContest.setTitle(title);
            codingContest.setDuration(duration);
            codingContest.setStartTime(java.time.LocalDateTime.parse(startTime));
            codingContest.setQuestions(questions);
            codingContestRepository.save(codingContest);
            return ResponseEntity.ok("Coding contest created successfully with title: " + title);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error creating coding contest: " + e.getMessage());
        }
    }

    public ResponseEntity<List<CodingContestWrapper>> getAllCodingContests() {
        List<CodingContest> codingContests = codingContestRepository.findAll();
        List<CodingContestWrapper> contestWrappers = new ArrayList<>();

        for (CodingContest contest : codingContests) {
            CodingContestWrapper wrapper = new CodingContestWrapper();
            wrapper.setId(contest.getId());
            wrapper.setTitle(contest.getTitle());
            wrapper.setDuration(contest.getDuration());
            wrapper.setStartTime(contest.getStartTime().toString());
            List<Integer> questionIds = new ArrayList<>();
            for (Question question : contest.getQuestions()) {
                questionIds.add(question.getId());
            }
            wrapper.setQuestionIds(questionIds);
            contestWrappers.add(wrapper);
        }

        return ResponseEntity.ok(contestWrappers);
    }

    public ResponseEntity<CodingContest> getCodingContestById(Integer id) {
        try {
            CodingContest codingContest = codingContestRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Coding contest not found"));
            return ResponseEntity.ok(codingContest);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
