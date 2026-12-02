package com.proptrust.dto;

import com.proptrust.entity.VerificationStatus;
import jakarta.validation.constraints.NotNull;

public class VerificationReviewDto {

    @NotNull(message = "Verification status is required")
    private VerificationStatus status;

    private String adminNotes;

    public VerificationReviewDto() {}

    public VerificationStatus getStatus() {
        return status;
    }

    public void setStatus(VerificationStatus status) {
        this.status = status;
    }

    public String getAdminNotes() {
        return adminNotes;
    }

    public void setAdminNotes(String adminNotes) {
        this.adminNotes = adminNotes;
    }
}
