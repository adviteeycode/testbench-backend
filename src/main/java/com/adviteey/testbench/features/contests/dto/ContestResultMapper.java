package com.adviteey.testbench.features.contests.dto;

import com.adviteey.testbench.features.contests.model.ContestResult;

public class ContestResultMapper {
    public static ContestResultDTO toDTO(ContestResult result) {
        return new ContestResultDTO(
            result.getId(),
            result.getScore(),
            result.getSubmittedAt(),
            result.getUser().getName(),
            result.getUser().getEmail()
        );
    }
}
