package com.proptrust.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "duplicate_flags")
public class DuplicateFlag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "new_property_id", nullable = false)
    private Property newProperty;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matched_property_id", nullable = false)
    private Property matchedProperty;

    @Column(name = "similarity_score", nullable = false)
    private Double similarityScore;

    @Column(name = "match_reasons", length = 500)
    private String matchReasons;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DuplicateStatus status = DuplicateStatus.PENDING_REVIEW;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;

    public DuplicateFlag() {}

    public DuplicateFlag(Property newProperty, Property matchedProperty, Double similarityScore, String matchReasons) {
        this.newProperty = newProperty;
        this.matchedProperty = matchedProperty;
        this.similarityScore = similarityScore;
        this.matchReasons = matchReasons;
        this.status = DuplicateStatus.PENDING_REVIEW;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Property getNewProperty() {
        return newProperty;
    }

    public void setNewProperty(Property newProperty) {
        this.newProperty = newProperty;
    }

    public Property getMatchedProperty() {
        return matchedProperty;
    }

    public void setMatchedProperty(Property matchedProperty) {
        this.matchedProperty = matchedProperty;
    }

    public Double getSimilarityScore() {
        return similarityScore;
    }

    public void setSimilarityScore(Double similarityScore) {
        this.similarityScore = similarityScore;
    }

    public String getMatchReasons() {
        return matchReasons;
    }

    public void setMatchReasons(String matchReasons) {
        this.matchReasons = matchReasons;
    }

    public DuplicateStatus getStatus() {
        return status;
    }

    public void setStatus(DuplicateStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }
}
