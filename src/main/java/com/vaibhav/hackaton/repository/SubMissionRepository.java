package com.vaibhav.hackaton.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Submission;
import com.vaibhav.hackaton.entity.Team;

public interface SubMissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByHackathon(Hackathon hackathon);
    // All submissions for a hackathon

    Optional<Submission> findByTeamAndHackathon(Team team, Hackathon hackathon);
    // A team can only submit once per hackathon

    boolean existsByTeamAndHackathon(Team team, Hackathon hackathon);
    // Check before allowing a submission
}