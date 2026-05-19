package com.vaibhav.hackaton.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vaibhav.hackaton.dtos.request.CreateTeamRequestDTO;
import com.vaibhav.hackaton.dtos.response.ApiResponseDTO;
import com.vaibhav.hackaton.dtos.response.TeamResponseDTO;
import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Team;
import com.vaibhav.hackaton.entity.TeamMember;
import com.vaibhav.hackaton.entity.User;
import com.vaibhav.hackaton.exception.ResourceNotFound;
import com.vaibhav.hackaton.repository.HackathonRepository;
import com.vaibhav.hackaton.repository.TeamMemberRepository;
import com.vaibhav.hackaton.repository.TeamRepository;
import com.vaibhav.hackaton.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TeamService 
{
   private final UserRepository userRepository;
   private final TeamRepository teamRepository;
   private final HackathonRepository hackathonRepository;
   private final TeamMemberRepository teamMemberRepository;
   public TeamResponseDTO createTeam(Long hackathonId, CreateTeamRequestDTO request, Long userId)
   {
      Hackathon hackathon=hackathonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon Not found bitch"));
      if(!hackathon.getStatus().equalsIgnoreCase("ACTIVE"))
      {
        throw new ResourceNotFound("Teams can only be created for active hacakathons");

      }
      User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFound("User not found"));
      
      if(teamRepository.existsByHackathonAndName(hackathon, request.getName()))
      {
        throw new ResourceNotFound("User is already part of a team in this hackathon");
      }
      if(teamMemberRepository.existsByTeamHackathonAndUser(hackathon,user))
      {
        throw new ResourceNotFound("User is already part of a team in this hackathon");
      }
      Team team=Team.builder()
      .name(request.getName())
      .hackathon(hackathon)
      .leader(user)
      .build();
      teamRepository.save(team);
List<String> members = teamMemberRepository.findByTeam(team)
        .stream()
        .map(member -> member.getUser().getName())
        .toList();

return new TeamResponseDTO(
        team.getId(),
        team.getName(),
        team.getHackathon().getTitle(),
        team.getLeader().getName(),
        members.size(),
        members,
        team.getCreatedAt()
);   
}
   public TeamResponseDTO joinTeam(Long teamId, Long userId)
   {
      Team team=teamRepository.findById(teamId).orElseThrow(()->new ResourceNotFound("Team not found"));

      User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFound("User not found andi"));
      if(teamMemberRepository.existsByTeamHackathonAndUser(team.getHackathon(),user))
      {
        throw new ResourceNotFound("User is already partof the team");

      }

      List<TeamMember> teamMembers = teamMemberRepository.findByTeam(team);
      if(teamMembers.size()>=team.getHackathon().getMaxTeamSize())
      {
        throw new ResourceNotFound("Team is already full");
      }
      
      TeamMember teamMember=TeamMember.builder()
      .team(team)
      .user(user)
      .build();
      teamMemberRepository.save(teamMember);
      List<String> members = teamMemberRepository.findByTeam(team)
        .stream()
        .map(member -> member.getUser().getName())
        .toList();

return new TeamResponseDTO(
        team.getId(),
        team.getName(),
        team.getHackathon().getTitle(),
        team.getLeader().getName(),
        members.size(),
        members,
        team.getCreatedAt()
);   


   }

 public List<TeamResponseDTO> getTeamsByHackathon(Long hackathonId)
 {
   Hackathon hackathon=hackathonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon not found"));

   List<Team> teams=teamRepository.findByHackathon(hackathon);

   return teams.stream().map(team->{
      List<String> members = teamMemberRepository.findByTeam(team)
        .stream()
        .map(member -> member.getUser().getName())
        .toList();
      return new TeamResponseDTO(
        team.getId(),
        team.getName(),
        team.getHackathon().getTitle(),
        team.getLeader().getName(),
        members.size(),
        members,
        team.getCreatedAt()
      );
   }).toList();
 }
 public TeamResponseDTO getTeamById(Long teamId, Long teamId2)
 {
   Team team=teamRepository.findById(teamId).orElseThrow(()-> new ResourceNotFound("Team not found"));
   List<String> members = teamMemberRepository.findByTeam(team)
        .stream()
        .map(member -> member.getUser().getName())
        .toList();
      return new TeamResponseDTO(
        team.getId(),
        team.getName(),
        team.getHackathon().getTitle(),
        team.getLeader().getName(),
        members.size(),
        members,
        team.getCreatedAt()
      );
 }


   public ApiResponseDTO leaveTeam(Long teamId,Long userId)
   {
      Team team=teamRepository.findById(teamId).orElseThrow(()-> new  ResourceNotFound("Team noty found"));
      User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFound("User not found"));
      if(team.getLeader().getId().equals(userId))
      {
        throw new ResourceNotFound("Team leader cannot leave the team");
      }
      List<TeamMember> teamMembers=teamMemberRepository.findByTeam(team);
      if(!teamMembers.stream().anyMatch(tm -> tm.getUser().getId().equals(userId)))
      {
        throw new ResourceNotFound("User is not a member of the team");
      }
teamMembers.stream()
    .filter(tm -> tm.getUser().getId().equals(userId))
    .forEach(teamMemberRepository::delete);      return new ApiResponseDTO(true,"User left the team successfully");
   }
}
