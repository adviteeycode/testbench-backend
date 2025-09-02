package com.adviteey.testbench.features.contests.model;

import java.time.LocalDateTime;
import java.util.List;

import com.adviteey.testbench.features.questions.model.Question;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Data
@Entity
public class CodingContest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String title;

    private int duration;

    private LocalDateTime startTime;

    @ManyToMany
    private List<Question> questions;
}
