package org.project.raisevoice.controller;

import jakarta.validation.Valid;
import org.project.raisevoice.dto.UserRequestDTO;
import org.project.raisevoice.dto.UserResponseDTO;
import org.project.raisevoice.entity.UserEntity;
import org.project.raisevoice.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.project.raisevoice.dto.LoginRequestDTO;
import org.project.raisevoice.dto.LoginResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Add User
    @PostMapping
    public UserResponseDTO addUser(
            @Valid @RequestBody UserRequestDTO userRequestDTO) {

        return userService.addUser(userRequestDTO);
    }

    // Get All Users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {

        return userService.getAllUsers();
    }
    @PostMapping("/login")
    public LoginResponseDTO login(
            @Valid @RequestBody LoginRequestDTO loginRequestDTO) {

        return userService.login(loginRequestDTO);
    }
}