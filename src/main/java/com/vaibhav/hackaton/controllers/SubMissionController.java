package com.vaibhav.hackaton.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vaibhav.hackaton.dtos.request.CreateSubmissionRequestDTO;
import com.vaibhav.hackaton.dtos.response.SubmissionResponseDTO;
import com.vaibhav.hackaton.service.SubmissionService;


import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class SubMissionController {

    private final SubmissionService submissionService;

    // POST /api/hackathons/{hackathonId}/submissions
    @PostMapping("/api/hackathons/{hackathonId}/submissions")
        public ResponseEntity<SubmissionResponseDTO> createSubmission(
            @PathVariable Long hackathonId,
            @RequestParam Long teamId,
            @RequestParam Long userId,
            @RequestBody CreateSubmissionRequestDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(submissionService.createSubmission(hackathonId, teamId, request, userId));
    }

    // GET /api/hackathons/{hackathonId}/submissions
    @GetMapping("/api/hackathons/{hackathonId}/submissions")
        public ResponseEntity<List<SubmissionResponseDTO>> getSubmissionsByHackathon(
            @PathVariable Long hackathonId) {

        return ResponseEntity
                .ok(submissionService.getSubmissionsByHackathon(hackathonId));
    }

    // GET /api/hackathons/{hackathonId}/submissions/team?teamId=
    @GetMapping("/api/hackathons/{hackathonId}/submissions/team")
    public ResponseEntity<SubmissionResponseDTO> getSubmissionByTeam(
            @PathVariable Long hackathonId,
            @RequestParam Long teamId) {

        return ResponseEntity
                .ok(submissionService.getSubmissionByTeam(teamId, hackathonId));
    }

    // PUT /api/submissions/{submissionId}
    @PutMapping("/api/submissions/{submissionId}")
    public ResponseEntity<SubmissionResponseDTO> updateSubmission(
            @PathVariable Long submissionId,
            @RequestParam Long userId,
            @RequestBody CreateSubmissionRequestDTO request) {

        return ResponseEntity
                .ok(submissionService.updateSubmission(submissionId, request, userId));
    }
}