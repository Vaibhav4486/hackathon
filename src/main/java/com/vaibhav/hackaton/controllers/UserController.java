package com.vaibhav.hackaton.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vaibhav.hackaton.dtos.request.RegisterRequestDTO;
import com.vaibhav.hackaton.dtos.response.UserResponseDTO;
import com.vaibhav.hackaton.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController 
{
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> regsiter(@RequestBody RegisterRequestDTO request)
    {
        UserResponseDTO response=userService.register(request);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long userId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(userId));
    }
    @GetMapping("/by-role")
    public ResponseEntity<List<UserResponseDTO>> getUserByRole(@RequestParam String role)
    {
         return ResponseEntity.status(HttpStatus.OK).body(userService.getUsersByRole(role));
    
}
 
}