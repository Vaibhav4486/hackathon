package com.vaibhav.hackaton.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.vaibhav.hackaton.dtos.request.RegisterRequestDTO;
import com.vaibhav.hackaton.dtos.response.UserResponseDTO;
import com.vaibhav.hackaton.entity.User;
import com.vaibhav.hackaton.exception.ResourceNotFound;
import com.vaibhav.hackaton.repository.UserRepository;

import lombok.Data;

@Service
@Data
public class UserService 
{
    private final UserRepository userRepository;

    public UserResponseDTO register(RegisterRequestDTO request)
    {
        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new ResourceNotFound("Email Already Exists");
            
        }
        User user=User.builder()
          .name(request.getName())
          .email(request.getEmail())
          .password(request.getPassword())
          .role(request.getRole())
          .skills(request.getSkills())
          .build();
        userRepository.save(user);
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getSkills(), user.getCreatedAt());
    }
    public UserResponseDTO getUserById(Long userId)
    {
        User user=userRepository.findById(userId).orElseThrow(()-> new ResourceNotFound("User Not Found"));
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getSkills(), user.getCreatedAt());
    }
    public List<UserResponseDTO> getUsersByRole(String role)
    {
        List<User> users=userRepository.findByRole(role);
        return users.stream().map(user-> new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getSkills(), user.getCreatedAt())).toList();
        
    }
    
}
