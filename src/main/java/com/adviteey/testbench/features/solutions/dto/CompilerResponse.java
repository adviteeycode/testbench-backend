package com.adviteey.testbench.features.solutions.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CompilerResponse {
    private String stdout;
    private String stderr;
    private String compile_output;
    private String message;
    private String token;
    private String time;
    private int memory;
    private Status status;

    @Data
    public static class Status {
        private int id;
        private String description;
    }
}
