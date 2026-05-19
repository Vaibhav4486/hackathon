package com.vaibhav.hackaton.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vaibhav.hackaton.dtos.request.CreateTeamRequestDTO;
import com.vaibhav.hackaton.dtos.response.ApiResponseDTO;
import com.vaibhav.hackaton.dtos.response.TeamResponseDTO;
import com.vaibhav.hackaton.service.TeamService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/hackathons/{hackathonId}/teams")
@RequiredArgsConstructor
public class TeamController 
{
    private final TeamService teamService;
    
    
    @PostMapping
    public ResponseEntity<TeamResponseDTO> createTeam(@PathVariable Long hackathonId, @RequestBody CreateTeamRequestDTO request, @RequestParam Long userId)
  {
    return ResponseEntity.status(201).body(teamService.createTeam(hackathonId, request, userId));
  }
  @GetMapping("/{teamId}")
  public ResponseEntity<TeamResponseDTO> getTeamById(@PathVariable Long hackathonId, @PathVariable Long teamId)
  {
    return ResponseEntity.ok(teamService.getTeamById(teamId, hackathonId));
  }

@PostMapping("/{teamId}/join")
  public ResponseEntity<TeamResponseDTO> joinTeam(@PathVariable Long teamId, @RequestParam Long userId)
  {
    return ResponseEntity.ok(teamService.joinTeam(teamId, userId));
  }

@DeleteMapping("/{teamId}/leave")  public ResponseEntity<ApiResponseDTO> leaveTeam(@PathVariable Long teamId, @RequestParam Long userId)
  {
      return ResponseEntity.ok(teamService.leaveTeam(teamId, userId));

  }
}

