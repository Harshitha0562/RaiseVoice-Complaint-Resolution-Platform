package org.project.raisevoice.controller;

import jakarta.validation.Valid;
import org.project.raisevoice.dto.ComplaintRequestDTO;
import org.project.raisevoice.dto.ComplaintResponseDTO;
import org.project.raisevoice.service.ComplaintService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(
            ComplaintService complaintService) {

        this.complaintService = complaintService;
    }


    @PostMapping
    public ComplaintResponseDTO createComplaint(
            @Valid @ModelAttribute
            ComplaintRequestDTO requestDTO,
            Authentication authentication) {

        String email =
                authentication.getName();

        return complaintService.createComplaint(
                requestDTO,
                email
        );
    }

    @GetMapping("/my")
    public List<ComplaintResponseDTO> getMyComplaints(
            Authentication authentication) {

        String email =
                authentication.getName();

        return complaintService.getMyComplaints(email);
    }

    @GetMapping("/{id}")
    public ComplaintResponseDTO getComplaintById(
            @PathVariable Long id,
            Authentication authentication) {

        String email =
                authentication.getName();

        return complaintService.getComplaintById(
                id,
                email
        );
    }

    @PutMapping("/{id}")
    public ComplaintResponseDTO updateComplaint(
            @PathVariable Long id,
            @Valid @RequestBody
            ComplaintRequestDTO requestDTO,
            Authentication authentication) {

        String email =
                authentication.getName();

        return complaintService.updateComplaint(
                id,
                requestDTO,
                email
        );
    }

    @DeleteMapping("/{id}")
    public String deleteComplaint(
            @PathVariable Long id,
            Authentication authentication) {

        String email =
                authentication.getName();

        complaintService.deleteComplaint(
                id,
                email
        );

        return "Complaint deleted successfully";
    }
}