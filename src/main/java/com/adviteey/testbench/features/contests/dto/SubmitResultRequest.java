package com.adviteey.testbench.features.contests.dto;

import lombok.Data;

@Data
public class SubmitResultRequest {
    private Long userId;
    private Long contestId;
    private int score;
}
