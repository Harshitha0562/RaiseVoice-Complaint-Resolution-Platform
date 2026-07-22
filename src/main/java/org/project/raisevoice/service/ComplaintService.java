package org.project.raisevoice.service;

import org.project.raisevoice.dto.ComplaintRequestDTO;
import org.project.raisevoice.dto.ComplaintResponseDTO;
import org.project.raisevoice.entity.ComplaintEntity;
import org.project.raisevoice.entity.ComplaintStatus;
import org.project.raisevoice.entity.UserEntity;
import org.project.raisevoice.exception.ComplaintNotFoundException;
import org.project.raisevoice.exception.UnauthorizedException;
import org.project.raisevoice.repository.ComplaintRepo;
import org.project.raisevoice.repository.UserRepo;
import org.springframework.stereotype.Service;
import org.project.raisevoice.entity.Role;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintRepo complaintRepo;
    private final UserRepo userRepo;

    public ComplaintService(
            ComplaintRepo complaintRepo,
            UserRepo userRepo) {

        this.complaintRepo = complaintRepo;
        this.userRepo = userRepo;
    }

    //add complaint
    public ComplaintResponseDTO createComplaint(
            ComplaintRequestDTO requestDTO,
            String email) {

        UserEntity user = userRepo
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        ComplaintEntity complaint =
                new ComplaintEntity();

        complaint.setTitle(requestDTO.getTitle());

        complaint.setDescription(
                requestDTO.getDescription()
        );

        complaint.setCategory(
                requestDTO.getCategory()
        );

        complaint.setStatus(
                ComplaintStatus.PENDING
        );

        complaint.setCreatedAt(
                LocalDateTime.now()
        );

        complaint.setUser(user);
        MultipartFile file =
                requestDTO.getProofImage();

        if (file != null && !file.isEmpty()) {

            try {

                String originalFileName =
                        file.getOriginalFilename();

                String cleanFileName =
                        originalFileName.replaceAll("\\s+", "_");

                String fileName =
                        UUID.randomUUID()
                                + "_"
                                + cleanFileName;

                Path uploadPath =
                        Paths.get("uploads/complaints");

                Files.createDirectories(uploadPath);

                Path filePath =
                        uploadPath.resolve(fileName);

                Files.copy(
                        file.getInputStream(),
                        filePath,
                        StandardCopyOption.REPLACE_EXISTING
                );

                complaint.setProofImage(
                        filePath.toString()
                );

            } catch (IOException e) {

                throw new RuntimeException(
                        "Failed to store proof image"
                );
            }
        }

        ComplaintEntity savedComplaint =
                complaintRepo.save(complaint);


        return convertToResponseDTO(savedComplaint);
    }

    //get my complaints
    private ComplaintResponseDTO convertToResponseDTO(
            ComplaintEntity complaint) {

        return new ComplaintResponseDTO(
                complaint.getId(),
                complaint.getTitle(),
                complaint.getDescription(),
                complaint.getCategory(),
                complaint.getStatus(),
                complaint.getCreatedAt(),
                complaint.getUser().getId(),

                complaint.getProofImage() == null
                        ? null
                        : "http://localhost:8080/files/complaints/"
                          + Paths.get(
                        complaint.getProofImage()
                ).getFileName(),

                complaint.getRemarks()
        );
    }
    public List<ComplaintResponseDTO> getMyComplaints(String email) {

        UserEntity user = userRepo
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        return complaintRepo
                .findByUser(user)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    //get complaints by id
    public ComplaintResponseDTO getComplaintById(
            Long complaintId,
            String email) {

        UserEntity user = userRepo
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        ComplaintEntity complaint =
                complaintRepo.findById(complaintId)
                        .orElseThrow(() ->
                                new ComplaintNotFoundException(
                                        "Complaint not found"
                                )
                        );


        if (!complaint.getUser().getId()
                .equals(user.getId())) {

            throw new UnauthorizedException(
                    "You are not assigned to this complaint"
            );
        }


        return convertToResponseDTO(complaint);
    }

    //update complaint
    public ComplaintResponseDTO updateComplaint(
            Long complaintId,
            ComplaintRequestDTO requestDTO,
            String email) {

        UserEntity user = userRepo
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        ComplaintEntity complaint =
                complaintRepo.findById(complaintId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Complaint not found"
                                )
                        );


        if (!complaint.getUser().getId()
                .equals(user.getId())) {

            throw new UnauthorizedException(
                    "You are not assigned to this complaint"
            );
        }


        if (complaint.getStatus()
                != ComplaintStatus.PENDING) {

            throw new RuntimeException(
                    "Only pending complaints can be updated"
            );
        }


        complaint.setTitle(
                requestDTO.getTitle()
        );

        complaint.setDescription(
                requestDTO.getDescription()
        );

        complaint.setCategory(
                requestDTO.getCategory()
        );


        ComplaintEntity updatedComplaint =
                complaintRepo.save(complaint);


        return convertToResponseDTO(
                updatedComplaint
        );
    }

    //delete Complaint
    public void deleteComplaint(
            Long complaintId,
            String email) {

        UserEntity user = userRepo
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );


        ComplaintEntity complaint =
                complaintRepo.findById(complaintId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Complaint not found"
                                )
                        );


        if (!complaint.getUser().getId()
                .equals(user.getId())) {

            throw new UnauthorizedException(
                    "You are not assigned to this complaint"
            );
        }


        if (complaint.getStatus()
                != ComplaintStatus.PENDING) {

            throw new RuntimeException(
                    "Only pending complaints can be deleted"
            );
        }


        complaintRepo.delete(complaint);
    }

    //assignment methods
    public ComplaintResponseDTO assignComplaint(
            Long complaintId,
            Long staffId) {

        ComplaintEntity complaint =
                complaintRepo.findById(complaintId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Complaint not found"
                                )
                        );

        UserEntity staff =
                userRepo.findById(staffId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Staff not found"
                                )
                        );

        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Staff ID: " + staffId);
        System.out.println("Staff Role: " + staff.getRole());

        System.out.println(
                "Before assignment: "
                        + complaint.getAssignedStaff()
        );

        if (staff.getRole() != Role.OFFICER) {
            throw new RuntimeException(
                    "Selected user is not an officer"
            );
        }

        complaint.setAssignedStaff(staff);
        complaint.setStatus(ComplaintStatus.ASSIGNED);

        System.out.println(
                "After assignment: "
                        + complaint.getAssignedStaff().getId()
        );

        ComplaintEntity updatedComplaint =
                complaintRepo.save(complaint);

        return convertToResponseDTO(updatedComplaint);
    }

    //get ony signed get assignedComplaints
    public List<ComplaintResponseDTO>
    getAssignedComplaints(String email) {

        List<ComplaintEntity> complaints =
                complaintRepo
                        .findByAssignedStaffEmail(email);

        return complaints.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    //updating the complaint status
    public ComplaintResponseDTO updateComplaintStatus(
            Long complaintId,
            String officerEmail,
            ComplaintStatus newStatus,
            String remarks) {

        ComplaintEntity complaint =
                complaintRepo.findById(complaintId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Complaint not found"
                                )
                        );

        if (complaint.getAssignedStaff() == null ||
                !complaint.getAssignedStaff()
                        .getEmail()
                        .equals(officerEmail)) {

            throw new UnauthorizedException(
                    "You are not assigned to this complaint"
            );
        }

        complaint.setStatus(newStatus);
        complaint.setRemarks(remarks);

        ComplaintEntity updatedComplaint =
                complaintRepo.save(complaint);

        return convertToResponseDTO(updatedComplaint);
    }

    //get all complaints to admin
    public List<ComplaintResponseDTO> getAllComplaints() {

        return complaintRepo.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    //get complaint by status
    public List<ComplaintResponseDTO> getComplaintsByStatus(
            ComplaintStatus status) {

        return complaintRepo.findByStatus(status)
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }
}