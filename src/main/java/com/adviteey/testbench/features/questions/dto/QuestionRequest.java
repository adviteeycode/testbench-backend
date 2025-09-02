package com.adviteey.testbench.features.questions.dto;

import lombok.Data;

@Data
public class QuestionRequest {
    private Integer id;

    private String title;

    private String explaination;

    private String topics;

    private String difficulty;

    private String solutionTemplate;

    private String constraints;

    private String exampleInput1;
    private String exampleOutput1;

    private String exampleInput2;
    private String exampleOutput2;

    private String exampleInput3;
    private String exampleOutput3;
}
