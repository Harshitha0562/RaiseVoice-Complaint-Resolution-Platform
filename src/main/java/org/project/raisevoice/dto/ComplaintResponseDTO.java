package org.project.raisevoice.dto;

import org.project.raisevoice.entity.ComplaintStatus;

import java.time.LocalDateTime;

public class ComplaintResponseDTO {

    private Long id;

    private String title;

    private String description;

    private String category;

    private ComplaintStatus status;

    private LocalDateTime createdAt;

    private Long userId;

    private String proofImage;

    private String remarks;


    public ComplaintResponseDTO() {
    }

    public ComplaintResponseDTO(
            Long id,
            String title,
            String description,
            String category,
            ComplaintStatus status,
            LocalDateTime createdAt,
            Long userId,
            String proofImage,
            String remarks) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
        this.createdAt = createdAt;
        this.userId = userId;
        this.proofImage = proofImage;
        this.remarks=remarks;
    }



    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Long getUserId() {
        return userId;
    }

    public String getProofImage() {
        return proofImage;
    }

    public void setProofImage(String proofImage) {
        this.proofImage = proofImage;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}