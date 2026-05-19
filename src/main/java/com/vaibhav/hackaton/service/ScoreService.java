package com.vaibhav.hackaton.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vaibhav.hackaton.dtos.request.ScoreSubmissionRequestDTO;
import com.vaibhav.hackaton.dtos.response.LeaderboardEntryDTO;
import com.vaibhav.hackaton.dtos.response.ScoreResponseDTO;
import com.vaibhav.hackaton.entity.Hackathon;
import com.vaibhav.hackaton.entity.Score;
import com.vaibhav.hackaton.entity.Submission;
import com.vaibhav.hackaton.entity.User;
import com.vaibhav.hackaton.exception.ResourceNotFound;
import com.vaibhav.hackaton.repository.HackathonRepository;
import com.vaibhav.hackaton.repository.ScoreRepository;
import com.vaibhav.hackaton.repository.SubMissionRepository;
import com.vaibhav.hackaton.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ScoreService 
{
    private final SubMissionRepository submissionRepository;
    private final ScoreRepository scoreRepository;
    private final UserRepository userRepository;
    private final HackathonRepository hackathonRepository;
    public ScoreResponseDTO scoreSubmission(Long submissionId, ScoreSubmissionRequestDTO request, Long userId)
    {
        Submission sub=submissionRepository.findById(submissionId).orElseThrow(()-> new ResourceNotFound("Submission not found"));
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFound("UserNot Found"));
        if(!user.getRole().equals("JUDGE"))
        {
            throw new ResourceNotFound("Sorry mate only jdges ca fucking score");
        }
        if(scoreRepository.existsBySubmissionAndJudge(sub,user))
        {
            throw new ResourceNotFound("You have already scored this submission");
        }
        if(request.getScore()<0 || request.getScore()>100)
        {
            throw new ResourceNotFound("Score must be between 0 and 100");
        }
        Score score=Score.builder()
                .submission(sub)
                .judge(user)
                .score(request.getScore())
                .build();
        scoreRepository.save(score);
        return  new ScoreResponseDTO(score.getId(),score.getJudge().getName(),score.getScore(),score.getFeedback(),score.getScoredAt());

                
    }

    public List<ScoreResponseDTO> getScoresForSubmission(Long submissionId)
    {
        Submission sub=submissionRepository.findById(submissionId).orElseThrow(()-> new ResourceNotFound("Submission not found"));
        List<Score> scores=scoreRepository.findBySubmission(sub);
        
        return scores.stream().map(score -> new ScoreResponseDTO(score.getId(),score.getJudge().getName(),score.getScore(),score.getFeedback(),score.getScoredAt())).toList();
    }
    public Double getAverageScore(Long submissionId)
    {
        Submission sub=submissionRepository.findById(submissionId).orElseThrow(()-> new ResourceNotFound("Submission not found"));
        List<Score> scores=scoreRepository.findBySubmission(sub);
        if(scores.isEmpty())
        {
            return 0.0;
        }

        return  scores.stream().mapToInt(Score::getScore).average().orElse(0.0);
    }
    public List<LeaderboardEntryDTO> getLeaderboard(Long hackathonId)
    {
        Hackathon hackathon=hackathonRepository.findById(hackathonId).orElseThrow(()-> new ResourceNotFound("Hackathon not found"));
        List<Submission> submissions=submissionRepository.findByHackathon(hackathon);
        return submissions.stream().map(sub -> {
            Double avgScore=getAverageScore(sub.getId());
            Integer totalScores=scoreRepository.findBySubmission(sub).size();
            return new LeaderboardEntryDTO(null,sub.getTeam().getName(),sub.getProjectTitle(),avgScore,totalScores);
        }).sorted(Comparator.comparing(LeaderboardEntryDTO::getAverageScore).reversed()).toList();
    }

    







}
