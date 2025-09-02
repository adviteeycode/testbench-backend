package com.adviteey.testbench.features.questions.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adviteey.testbench.features.questions.model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
}
