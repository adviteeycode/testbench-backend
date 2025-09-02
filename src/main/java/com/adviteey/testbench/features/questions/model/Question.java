package com.adviteey.testbench.features.questions.model;

import com.adviteey.testbench.features.testcases.model.Testcase;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    private String explaination;

    private String topics;

    private String difficulty;

    private String solutionTemplate;

    private String solutionMethodName;

    private String expectedOutput;

    private String constraints;

    private String exampleInput1;

    private String exampleOutput1;

    private String exampleInput2;

    private String exampleOutput2;

    private String exampleInput3;

    private String exampleOutput3;

    @ManyToOne
    private Testcase testcase;
}
