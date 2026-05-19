package com.vaibhav.hackaton.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Team;
import com.vaibhav.hackaton.entity.User;

public interface TeamRepository extends JpaRepository<Team, Long> {

    List<Team> findByHackathon(Hackathon hackathon);
    // All teams registered in a hackathon

    Optional<Team> findByHackathonAndLeader(Hackathon hackathon, User leader);
    // Check if this user already leads a team in this hackathon

boolean existsByHackathonAndName(Hackathon hackathon, String name);    // Prevent duplicate team names in the same hackathon
}
