package org.project.raisevoice.controller;

import jakarta.validation.Valid;
import org.project.raisevoice.dto.ComplaintResponseDTO;
import org.project.raisevoice.dto.UpdateComplaintStatusRequestDTO;
import org.project.raisevoice.service.ComplaintService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/officer")
public class OfficerController {

    private final ComplaintService complaintService;

    public OfficerController(
            ComplaintService complaintService) {

        this.complaintService = complaintService;
    }

    @GetMapping("/complaints")
    public List<ComplaintResponseDTO>
    getAssignedComplaints(
            Authentication authentication) {

        String email = authentication.getName();

        return complaintService
                .getAssignedComplaints(email);
    }

    @PutMapping("/complaints/{complaintId}/status")
    public ComplaintResponseDTO updateComplaintStatus(
            @PathVariable Long complaintId,
            @Valid @RequestBody
            UpdateComplaintStatusRequestDTO request,
            Authentication authentication) {

        String officerEmail =
                authentication.getName();

        return complaintService.updateComplaintStatus(
                complaintId,
                authentication.getName(),
                request.getStatus(),
                request.getRemarks()
        );
    }
}