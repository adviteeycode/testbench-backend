package com.adviteey.testbench.features.contests.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adviteey.testbench.features.contests.model.CodingContest;

@Repository
public interface CodingContestRepository extends JpaRepository<CodingContest, Integer> {
}
