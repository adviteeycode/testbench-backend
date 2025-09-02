package com.adviteey.testbench.features.contests.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ContestResultDTO {
    private Long id;
    private Integer score;
    private LocalDateTime submittedAt;
    private String name;   // from user
    private String email;  // from user

    public ContestResultDTO(Long id, Integer score, LocalDateTime submittedAt, String name, String email) {
        this.id = id;
        this.score = score;
        this.submittedAt = submittedAt;
        this.name = name;
        this.email = email;
    }

    // Getters and setters
}
