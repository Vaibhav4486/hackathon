package com.vaibhav.hackaton.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamResponseDTO {
    private Long id;
    private String name;
    private String hackathonTitle;
    private String leaderName;
    private Integer memberCount;
    private List<String> members;
    private LocalDateTime createdAt;
}