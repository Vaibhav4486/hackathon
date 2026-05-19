package com.vaibhav.hackaton.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardEntryDTO {
    private Integer rank;
    private String teamName;
    private String projectTitle;
    private Double averageScore;
    private Integer totalJudgesScored;
}