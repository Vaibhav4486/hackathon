package com.vaibhav.hackaton.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Team;
import com.vaibhav.hackaton.entity.TeamMember;
import com.vaibhav.hackaton.entity.User;

public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {

    List<TeamMember> findByTeam(Team team);
    // Get all members of a team

    List<TeamMember> findByUser(User user);
    // Get all teams a user has joined across all hackathons

    boolean existsByTeamAndUser(Team team, User user);
    // Check if user is already in this team

boolean existsByTeamHackathonAndUser(Hackathon hackathon, User user);    // Check if user is already in ANY team in this hackathon
    // Prevents one person joining multiple teams in same hackathon
}