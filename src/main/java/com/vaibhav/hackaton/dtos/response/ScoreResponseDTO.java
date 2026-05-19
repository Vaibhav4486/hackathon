package com.vaibhav.hackaton.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreResponseDTO {
    private Long id;
    private String judgeName;
    private Integer score;
    private String feedback;
    private LocalDateTime scoredAt;
}