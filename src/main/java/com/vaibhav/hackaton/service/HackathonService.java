package com.vaibhav.hackaton.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vaibhav.hackaton.dtos.request.CreateHackathonRequestDTO;
import com.vaibhav.hackaton.dtos.response.HackathonResponseDTO;
import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.User;
import com.vaibhav.hackaton.exception.ResourceNotFound;
import com.vaibhav.hackaton.repository.HackathonRepository;
import com.vaibhav.hackaton.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HackathonService 
{
    private final HackathonRepository hackathonRepository;
    private final UserRepository userRepository;
    public HackathonResponseDTO createHackathon(CreateHackathonRequestDTO request, Long userId)
    {
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFound("User Not found"));
        if(!user.getRole().equalsIgnoreCase("organizer"))
        {
            throw new ResourceNotFound("Only Organizers can create hackathons");
        }
        if(!request.getStartDate().isBefore(request.getEndDate()))
        {
            throw new ResourceNotFound("Start Date must be before End Date");
        }
        Hackathon hackathon=Hackathon.builder()
           .title(request.getTitle())
           .description(request.getDescription())
           .theme(request.getTheme())
           .startDate(request.getStartDate().toLocalDate())
           .endDate(request.getEndDate().toLocalDate())
           .maxTeamSize(request.getMaxTeamSize())
           .status("UPCOMING")
           .organizer(user)
           .build();
        hackathonRepository.save(hackathon);
        return new HackathonResponseDTO(hackathon.getId(), hackathon.getTitle(), hackathon.getDescription(), hackathon.getTheme(), hackathon.getStartDate().atStartOfDay(), hackathon.getEndDate().atStartOfDay(), hackathon.getMaxTeamSize(), hackathon.getStatus(), hackathon.getOrganizer().getName(), hackathon.getCreatedAt());

    }
    public List<HackathonResponseDTO> getAllHackathons()
    {
        List<Hackathon> hackathons=hackathonRepository.findAllByOrderByStartDateAsc();
        return hackathons.stream().map(hackathon-> new HackathonResponseDTO(hackathon.getId(), hackathon.getTitle(), hackathon.getDescription(), hackathon.getTheme(), hackathon.getStartDate().atStartOfDay(), hackathon.getEndDate().atStartOfDay(), hackathon.getMaxTeamSize(), hackathon.getStatus(), hackathon.getOrganizer().getName(), hackathon.getCreatedAt())).toList();
        
    }
    public HackathonResponseDTO getHackathonById(Long hackathonId)
    {
        Hackathon hackathon=hackathonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon Not Found ra"));
        return new HackathonResponseDTO(hackathon.getId(), hackathon.getTitle(), hackathon.getDescription(), hackathon.getTheme(), hackathon.getStartDate().atStartOfDay(), hackathon.getEndDate().atStartOfDay(), hackathon.getMaxTeamSize(), hackathon.getStatus(), hackathon.getOrganizer().getName(), hackathon.getCreatedAt());
    }
    public List<HackathonResponseDTO> filterByStatus(String status)
    {
        List<Hackathon> hackathons=hackathonRepository.findByStatus(status);
        return hackathons.stream().map(hackathon-> new HackathonResponseDTO(hackathon.getId(), hackathon.getTitle(), hackathon.getDescription(), hackathon.getTheme(), hackathon.getStartDate().atStartOfDay(), hackathon.getEndDate().atStartOfDay(), hackathon.getMaxTeamSize(), hackathon.getStatus(), hackathon.getOrganizer().getName(), hackathon.getCreatedAt())).toList();
    }
    public List<HackathonResponseDTO> searchByTheme(String theme)
    {
        List<Hackathon> hackathons=hackathonRepository.findByThemeContainingIgnoreCase(theme);
        return hackathons.stream().map(hackathon-> new HackathonResponseDTO(hackathon.getId(), hackathon.getTitle(), hackathon.getDescription(), hackathon.getTheme(), hackathon.getStartDate().atStartOfDay(), hackathon.getEndDate().atStartOfDay(), hackathon.getMaxTeamSize(), hackathon.getStatus(), hackathon.getOrganizer().getName(), hackathon.getCreatedAt())).toList();
    }
    public HackathonResponseDTO updateStatus(Long hackathonId, String status, Long userId)
    {
        Hackathon hackathon=hackathonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon not foundi andi"));
        if(!hackathon.getOrganizer().getId().equals(userId))
        {
            throw new ResourceNotFound("Only oragnizer can update hacakthn status");
        }
        if(!status.equals("UPCOMING") && !status.equals("ACTIVE") && !status.equals("ENDED"))
        {
            throw new ResourceNotFound("Invalid Status");
        }
        hackathon.setStatus(status);
        hackathonRepository.save(hackathon);
                return new HackathonResponseDTO(hackathon.getId(), hackathon.getTitle(), hackathon.getDescription(), hackathon.getTheme(), hackathon.getStartDate().atStartOfDay(), hackathon.getEndDate().atStartOfDay(), hackathon.getMaxTeamSize(), hackathon.getStatus(), hackathon.getOrganizer().getName(), hackathon.getCreatedAt());
    }





}
