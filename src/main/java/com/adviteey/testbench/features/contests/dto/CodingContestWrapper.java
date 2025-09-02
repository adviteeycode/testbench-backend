package com.adviteey.testbench.features.contests.dto;

import java.util.List;

import lombok.Data;

@Data
public class CodingContestWrapper {
    private Integer id;
    private String title;
    private int duration;
    private String startTime;
    private List<Integer> questionIds;
}
