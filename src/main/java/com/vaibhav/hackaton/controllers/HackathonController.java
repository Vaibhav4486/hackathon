package com.vaibhav.hackaton.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vaibhav.hackaton.dtos.request.CreateHackathonRequestDTO;
import com.vaibhav.hackaton.dtos.response.HackathonResponseDTO;
import com.vaibhav.hackaton.service.HackathonService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/hackathons")
@RequiredArgsConstructor
public class HackathonController 
{
    private final HackathonService hackathonService;
    @PostMapping
    public ResponseEntity<HackathonResponseDTO> create(@RequestBody CreateHackathonRequestDTO request,@RequestParam Long userId)
    {
        return ResponseEntity.ok(hackathonService.createHackathon(request,userId));
        
    }
    @GetMapping
    public ResponseEntity<List<HackathonResponseDTO>> getAll()
    {
        return ResponseEntity.ok(hackathonService.getAllHackathons());
    }
    @GetMapping("/{hackathonId}")
    public ResponseEntity<HackathonResponseDTO> getById(@PathVariable Long hackathonId)
    {
        return ResponseEntity.ok(hackathonService.getHackathonById(hackathonId));
    }
    @GetMapping("/filter")
    public ResponseEntity<List<HackathonResponseDTO>> filterByStatus(@RequestParam String status)
    {
        return ResponseEntity.ok(hackathonService.filterByStatus(status));

    }
    @GetMapping("/search")
    public ResponseEntity<List<HackathonResponseDTO>> searchByTheme(@RequestParam String theme)
    {
        return ResponseEntity.ok(hackathonService.searchByTheme(theme));
    }
    @PatchMapping("/{hackathonId}/status")
    public ResponseEntity<HackathonResponseDTO> updateStatus(@PathVariable Long hackathonId, @RequestParam String status, @RequestParam Long userId)
    {
        return ResponseEntity.ok(hackathonService.updateStatus(hackathonId, status, userId));
    }
}
