package com.adviteey.testbench.features.contests.model;

import java.time.LocalDateTime;

import com.adviteey.testbench.features.auth.model.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "contestResults")
public class ContestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long contestId;

    private Integer score;

    private LocalDateTime submittedAt;

    @ManyToOne
    @JoinColumn(name = "userId")
    private Users user;

    // getters and setters
}
