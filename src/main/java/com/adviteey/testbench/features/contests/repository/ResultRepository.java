package com.adviteey.testbench.features.contests.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adviteey.testbench.features.contests.model.ContestResult;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<ContestResult, Long> {
    
    List<ContestResult> findByUserId(Long userId);

    List<ContestResult> findByContestId(Long contestId);

    List<ContestResult> findByUserIdAndContestId(Long userId, Long contestId);

    List<ContestResult> findByContestIdOrderByScoreDesc(Long contestId);
    
}
