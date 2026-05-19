package com.vaibhav.hackaton.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateSubmissionRequestDTO {
    private String projectTitle;
    private String description;
    private String repoUrl;
    private String demoUrl;
}