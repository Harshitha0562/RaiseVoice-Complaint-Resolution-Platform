package org.project.raisevoice.dto;

import jakarta.validation.constraints.NotNull;

public class AssignComplaintRequestDTO {

    @NotNull(message = "Staff ID is required")
    private Long staffId;

    public AssignComplaintRequestDTO() {
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }
}