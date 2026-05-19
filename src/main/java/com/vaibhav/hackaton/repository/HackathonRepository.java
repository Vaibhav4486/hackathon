package com.vaibhav.hackaton.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.User;

public interface HackathonRepository extends JpaRepository<Hackathon, Long> {

    List<Hackathon> findByOrganizer(User organizer);
    // All hackathons created by a specific organizer

    List<Hackathon> findByStatus(String status);
    // Filter by UPCOMING, ACTIVE, ENDED

    List<Hackathon> findByThemeContainingIgnoreCase(String theme);
    // Search hackathons by theme keyword

    List<Hackathon> findAllByOrderByStartDateAsc();
    // All hackathons sorted by upcoming first
}