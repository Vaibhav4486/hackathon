package com.vaibhav.hackaton.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vaibhav.hackaton.dtos.request.ScoreSubmissionRequestDTO;
import com.vaibhav.hackaton.dtos.response.LeaderboardEntryDTO;
import com.vaibhav.hackaton.dtos.response.ScoreResponseDTO;
import com.vaibhav.hackaton.service.ScoreService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/submissions/{submissionId}/scores")
@RequiredArgsConstructor
public class ScoreController 
{
    private final ScoreService scoreService;
    @PostMapping
    public ResponseEntity<ScoreResponseDTO> score(@PathVariable Long submissionId, @RequestBody ScoreSubmissionRequestDTO request, @RequestParam Long userId)
    {
        return ResponseEntity.ok(scoreService.scoreSubmission(submissionId, request, userId));
    }
    @GetMapping
    public ResponseEntity<List<ScoreResponseDTO>> getScores(@PathVariable Long submissionId)
    {
        return ResponseEntity.ok(scoreService.getScoresForSubmission(submissionId));
    }

    @GetMapping("/average")
    public ResponseEntity<Double> getAverage(@PathVariable Long submissionId)
    {
        return ResponseEntity.ok(scoreService.getAverageScore(submissionId));
    }
    @GetMapping("/leaderboard")
    public ResponseEntity<List<LeaderboardEntryDTO>> getLeaderboard(@RequestParam Long hackathonId)
    {
        return ResponseEntity.ok(scoreService.getLeaderboard(hackathonId));
    }

    
    
}
