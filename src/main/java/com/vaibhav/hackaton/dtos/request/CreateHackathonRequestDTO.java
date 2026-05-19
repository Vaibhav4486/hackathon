package com.vaibhav.hackaton.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateHackathonRequestDTO {
    private String title;
    private String description;
    private String theme;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Integer maxTeamSize;
}