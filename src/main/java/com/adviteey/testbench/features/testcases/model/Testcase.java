package com.adviteey.testbench.features.testcases.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Testcase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // e.g., "List<int[]> inputs ="
    private String dataType;

    // e.g., "Arrays.asList(new int[]{0,1,0}, new int[]{0,2,1,0}, ... );"
    @Column(length = 2000)
    private String payload;

}
