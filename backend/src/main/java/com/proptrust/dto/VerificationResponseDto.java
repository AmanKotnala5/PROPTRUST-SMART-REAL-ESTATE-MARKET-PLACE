package com.proptrust.dto;

import com.proptrust.entity.VerificationStatus;
import java.time.LocalDateTime;

public class VerificationResponseDto {

    private Long id;
    private Long propertyId;
    private String propertyTitle;
    private String ownerName;
    private String ownerEmail;
    private String ownershipDocUrl;
    private String identityProofUrl;
    private String taxReceiptUrl;
    private String reraRegistrationNumber;
    private VerificationStatus verificationStatus;
    private String adminNotes;
    private String reviewedByName;
    private LocalDateTime reviewedAt;
    private LocalDateTime createdAt;

    public VerificationResponseDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public String getPropertyTitle() {
        return propertyTitle;
    }

    public void setPropertyTitle(String propertyTitle) {
        this.propertyTitle = propertyTitle;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public String getOwnershipDocUrl() {
        return ownershipDocUrl;
    }

    public void setOwnershipDocUrl(String ownershipDocUrl) {
        this.ownershipDocUrl = ownershipDocUrl;
    }

    public String getIdentityProofUrl() {
        return identityProofUrl;
    }

    public void setIdentityProofUrl(String identityProofUrl) {
        this.identityProofUrl = identityProofUrl;
    }

    public String getTaxReceiptUrl() {
        return taxReceiptUrl;
    }

    public void setTaxReceiptUrl(String taxReceiptUrl) {
        this.taxReceiptUrl = taxReceiptUrl;
    }

    public String getReraRegistrationNumber() {
        return reraRegistrationNumber;
    }

    public void setReraRegistrationNumber(String reraRegistrationNumber) {
        this.reraRegistrationNumber = reraRegistrationNumber;
    }

    public VerificationStatus getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(VerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public String getAdminNotes() {
        return adminNotes;
    }

    public void setAdminNotes(String adminNotes) {
        this.adminNotes = adminNotes;
    }

    public String getReviewedByName() {
        return reviewedByName;
    }

    public void setReviewedByName(String reviewedByName) {
        this.reviewedByName = reviewedByName;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
