package org.project.raisevoice.service;

import org.project.raisevoice.dto.LoginResponseDTO;
import org.project.raisevoice.dto.LoginRequestDTO;
import org.project.raisevoice.dto.UserRequestDTO;
import org.project.raisevoice.dto.UserResponseDTO;
import org.project.raisevoice.entity.UserEntity;
import org.project.raisevoice.exception.EmailAlreadyExistsException;
import org.project.raisevoice.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.project.raisevoice.exception.InvalidCredentialsException;
import org.project.raisevoice.security.JwtService;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserService(
            UserRepo userRepo,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {

        UserEntity user = userRepo
                .findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid email or password")
                );

        boolean passwordMatches =
                passwordEncoder.matches(
                        loginRequestDTO.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token =
                jwtService.generateToken(
                        user.getEmail(),
                        user.getRole().name()
                );

        return new LoginResponseDTO(token);
    }

    public UserResponseDTO addUser(UserRequestDTO userRequestDTO) {

        if (userRepo.existsByEmail(userRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        UserEntity user = new UserEntity();

        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());

        String encodedPassword =
                passwordEncoder.encode(userRequestDTO.getPassword());

        user.setPassword(encodedPassword);

        user.setRole(userRequestDTO.getRole());

        UserEntity savedUser = userRepo.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public List<UserResponseDTO> getAllUsers() {

        return userRepo.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                ))
                .collect(Collectors.toList());
    }
}