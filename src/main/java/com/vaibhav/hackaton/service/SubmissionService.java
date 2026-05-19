package com.vaibhav.hackaton.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.vaibhav.hackaton.dtos.request.CreateSubmissionRequestDTO;
import com.vaibhav.hackaton.dtos.response.SubmissionResponseDTO;
import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Submission;
import com.vaibhav.hackaton.entity.Team;
import com.vaibhav.hackaton.exception.ResourceNotFound;
import com.vaibhav.hackaton.repository.HackathonRepository;
import com.vaibhav.hackaton.repository.SubMissionRepository;
import com.vaibhav.hackaton.repository.TeamRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubmissionService 
{
    private final HackathonRepository hacakthonRepository;
    private final TeamRepository teamRepository;
    private final SubMissionRepository submissionRepository;
     public SubmissionResponseDTO createSubmission(Long hackathonId, Long teamId, CreateSubmissionRequestDTO request, Long userId)
     {
        Hackathon hackathon=hacakthonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon not found"));
       if(!hackathon.getStatus().equals("ACTIVE"))
       {
         throw new ResourceNotFound("Hackathon isnot active");
       }
       Team team=teamRepository.findById(teamId).orElseThrow(()-> new ResourceNotFound("Team not found"));
        
       if(!team.getLeader().getId().equals(userId))
       {
            throw new ResourceNotFound("Only team leader can submitt");
       }
       if(!team.getHackathon().getId().equals(hackathonId))
       {
         throw new ResourceNotFound("Team does not belong to the hackathon");
       }
       if(submissionRepository.existsByTeamAndHackathon(team,hackathon))
       {
          throw new ResourceNotFound("Team already made a submission");
       }
       Submission sub=Submission.builder()
          .team(team)
          .hackathon(hackathon)
          .projectTitle(request.getProjectTitle())
          .description(request.getDescription())
          .repoUrl(request.getRepoUrl())
          .demoUrl(request.getDemoUrl())
          .build();
          submissionRepository.save(sub);
            return new SubmissionResponseDTO(
                sub.getId(),
                sub.getTeam().getName(),
                sub.getHackathon().getTitle(),
                sub.getProjectTitle(),
                sub.getDescription(),
                sub.getRepoUrl(),
                sub.getDemoUrl(),
                sub.getSubmittedAt()

            );
          

     }
     public List<SubmissionResponseDTO> getSubmissionsByHackathon(Long hackathonId)
     {
        Hackathon hackathon=hacakthonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hacakthon not found"));
        List<Submission> submissions=submissionRepository.findByHackathon(hackathon);
        return submissions.stream().map(sub -> new SubmissionResponseDTO(
            sub.getId(),
            sub.getTeam().getName(),
            sub.getHackathon().getTitle(),
            sub.getProjectTitle(),
            sub.getDescription(),
            sub.getRepoUrl(),
            sub.getDemoUrl(),
            sub.getSubmittedAt()
        )).collect(Collectors.toList());
     }
     public SubmissionResponseDTO getSubmissionByTeam(Long teamId, Long hackathonId)
     {
        Team team=teamRepository.findById(teamId).orElseThrow(()-> new ResourceNotFound("Team not found"));
        Hackathon hackathon=hacakthonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon not found"));
        Submission sub=submissionRepository.findByTeamAndHackathon(team,hackathon).orElseThrow(()-> new ResourceNotFound("Submission not found"));

        return new SubmissionResponseDTO(
                sub.getId(),
                sub.getTeam().getName(),
                sub.getHackathon().getTitle(),
                sub.getProjectTitle(),
                sub.getDescription(),
                sub.getRepoUrl(),
                sub.getDemoUrl(),
                sub.getSubmittedAt()

            );
     }
     public SubmissionResponseDTO updateSubmission(Long submissionId, CreateSubmissionRequestDTO request, Long userId)
      {
        Submission sub=submissionRepository.findById(submissionId).orElseThrow(()->new ResourceNotFound("Submission not found"));
        if(!sub.getTeam().getLeader().getId().equals(userId))
        {
          throw new ResourceNotFound("Only team leader can update the submission");
        }
        if(!sub.getHackathon().getStatus().equals("ACTIVE"))
        {
             throw new ResourceNotFound("Hackathon is not active");
             
        }
        sub.setProjectTitle(request.getProjectTitle());
        sub.setDescription(request.getDescription());
        sub.setRepoUrl(request.getRepoUrl());
        sub.setDemoUrl(request.getDemoUrl());
        submissionRepository.save(sub);
        return new SubmissionResponseDTO(
            sub.getId(),
            sub.getTeam().getName(),
            sub.getHackathon().getTitle(),
            sub.getProjectTitle(),
            sub.getDescription(),
            sub.getRepoUrl(),
            sub.getDemoUrl(),
            sub.getSubmittedAt()
        );
      }  
    }