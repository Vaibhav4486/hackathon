package com.vaibhav.hackaton.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionResponseDTO {
    private Long id;
    private String projectTitle;
    private String description;
    private String repoUrl;
    private String demoUrl;
    private String teamName;
    private String hackathonTitle;
    private LocalDateTime submittedAt;
}