package com.vaibhav.hackaton.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Score;
import com.vaibhav.hackaton.entity.Submission;
import com.vaibhav.hackaton.entity.User;

public interface ScoreRepository extends JpaRepository<Score, Long> {

    List<Score> findBySubmission(Submission submission);
    // All scores given to one submission

    boolean existsBySubmissionAndJudge(Submission submission, User judge);
    // A judge can only score a submission once

    List<Score> findByJudge(User judge);
    // All scores given by a specific judge

    List<Score> findBySubmission_Hackathon(Hackathon hackathon);
    // All scores across all submissions in a hackathon
    // Used for leaderboard calculation
}
