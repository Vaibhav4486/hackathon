package com.vaibhav.hackaton.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreSubmissionRequestDTO {
    private Integer score;
    private String feedback;
}