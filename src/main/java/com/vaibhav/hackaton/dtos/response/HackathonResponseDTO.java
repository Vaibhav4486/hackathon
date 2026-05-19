package com.vaibhav.hackaton.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HackathonResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String theme;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Integer maxTeamSize;
    private String status;
    private String organizerName;
    private LocalDateTime createdAt;
}