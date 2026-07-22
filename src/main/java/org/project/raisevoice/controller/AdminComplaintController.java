package org.project.raisevoice.controller;

import jakarta.validation.Valid;
import org.project.raisevoice.dto.AssignComplaintRequestDTO;
import org.project.raisevoice.dto.ComplaintResponseDTO;
import org.project.raisevoice.entity.ComplaintStatus;
import org.project.raisevoice.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/complaints")
public class AdminComplaintController {

    private final ComplaintService complaintService;

    public AdminComplaintController(
            ComplaintService complaintService) {

        this.complaintService = complaintService;
    }

    @PutMapping("/{complaintId}/assign")
    public ComplaintResponseDTO assignComplaint(
            @PathVariable Long complaintId,
            @Valid @RequestBody AssignComplaintRequestDTO request) {

        return complaintService.assignComplaint(
                complaintId,
                request.getStaffId()
        );
    }

    @GetMapping
    public List<ComplaintResponseDTO> getAllComplaints() {

        return complaintService.getAllComplaints();
    }

    @GetMapping("/status/{status}")
    public List<ComplaintResponseDTO> getByStatus(
            @PathVariable ComplaintStatus status) {

        return complaintService
                .getComplaintsByStatus(status);
    }
}