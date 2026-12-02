package com.proptrust.dto;

import com.proptrust.entity.DuplicateStatus;
import java.time.LocalDateTime;

public class DuplicateFlagDto {

    private Long id;
    private Long newPropertyId;
    private String newPropertyTitle;
    private String newPropertyAddress;
    private String newPropertyOwner;
    private Long matchedPropertyId;
    private String matchedPropertyTitle;
    private String matchedPropertyAddress;
    private String matchedPropertyOwner;
    private Double similarityScore;
    private String matchReasons;
    private DuplicateStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;

    public DuplicateFlagDto() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNewPropertyId() {
        return newPropertyId;
    }

    public void setNewPropertyId(Long newPropertyId) {
        this.newPropertyId = newPropertyId;
    }

    public String getNewPropertyTitle() {
        return newPropertyTitle;
    }

    public void setNewPropertyTitle(String newPropertyTitle) {
        this.newPropertyTitle = newPropertyTitle;
    }

    public String getNewPropertyAddress() {
        return newPropertyAddress;
    }

    public void setNewPropertyAddress(String newPropertyAddress) {
        this.newPropertyAddress = newPropertyAddress;
    }

    public String getNewPropertyOwner() {
        return newPropertyOwner;
    }

    public void setNewPropertyOwner(String newPropertyOwner) {
        this.newPropertyOwner = newPropertyOwner;
    }

    public Long getMatchedPropertyId() {
        return matchedPropertyId;
    }

    public void setMatchedPropertyId(Long matchedPropertyId) {
        this.matchedPropertyId = matchedPropertyId;
    }

    public String getMatchedPropertyTitle() {
        return matchedPropertyTitle;
    }

    public void setMatchedPropertyTitle(String matchedPropertyTitle) {
        this.matchedPropertyTitle = matchedPropertyTitle;
    }

    public String getMatchedPropertyAddress() {
        return matchedPropertyAddress;
    }

    public void setMatchedPropertyAddress(String matchedPropertyAddress) {
        this.matchedPropertyAddress = matchedPropertyAddress;
    }

    public String getMatchedPropertyOwner() {
        return matchedPropertyOwner;
    }

    public void setMatchedPropertyOwner(String matchedPropertyOwner) {
        this.matchedPropertyOwner = matchedPropertyOwner;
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
