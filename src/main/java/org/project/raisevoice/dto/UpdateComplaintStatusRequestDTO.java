package org.project.raisevoice.dto;

import jakarta.validation.constraints.NotNull;
import org.project.raisevoice.entity.ComplaintStatus;


public class UpdateComplaintStatusRequestDTO {

    @NotNull(message = "Status is required")
    private ComplaintStatus status;

    private String remarks;

    public UpdateComplaintStatusRequestDTO() {
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(ComplaintStatus status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}