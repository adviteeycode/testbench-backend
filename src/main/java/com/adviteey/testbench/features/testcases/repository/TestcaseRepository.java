package com.adviteey.testbench.features.testcases.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adviteey.testbench.features.testcases.model.Testcase;

@Repository
public interface TestcaseRepository extends JpaRepository<Testcase, Integer> {   
}
