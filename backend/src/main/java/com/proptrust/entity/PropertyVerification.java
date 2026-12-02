package com.proptrust.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "property_verifications")
public class PropertyVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id", nullable = false, unique = true)
    private Property property;

    @Column(name = "ownership_doc_url", length = 255)
    private String ownershipDocUrl;

    @Column(name = "identity_proof_url", length = 255)
    private String identityProofUrl;

    @Column(name = "tax_receipt_url", length = 255)
    private String taxReceiptUrl;

    @Column(name = "rera_registration_number", length = 80)
    private String reraRegistrationNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", nullable = false, length = 30)
    private VerificationStatus verificationStatus = VerificationStatus.PENDING_VERIFICATION;

    @Column(name = "admin_notes", columnDefinition = "TEXT")
    private String adminNotes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reviewed_by")
    private User reviewedBy;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public PropertyVerification() {}

    public PropertyVerification(Property property) {
        this.property = property;
        this.verificationStatus = VerificationStatus.PENDING_VERIFICATION;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Property getProperty() {
        return property;
    }

    public void setProperty(Property property) {
        this.property = property;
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

    public User getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(User reviewedBy) {
        this.reviewedBy = reviewedBy;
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

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
