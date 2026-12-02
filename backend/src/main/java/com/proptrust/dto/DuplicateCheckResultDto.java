package com.proptrust.dto;

public class DuplicateCheckResultDto {
    private boolean duplicateSuspected;
    private Double highestScore;
    private Long matchedPropertyId;
    private String matchedPropertyTitle;
    private String matchReasons;

    public DuplicateCheckResultDto() {}

    public DuplicateCheckResultDto(boolean duplicateSuspected, Double highestScore, Long matchedPropertyId, String matchedPropertyTitle, String matchReasons) {
        this.duplicateSuspected = duplicateSuspected;
        this.highestScore = highestScore;
        this.matchedPropertyId = matchedPropertyId;
        this.matchedPropertyTitle = matchedPropertyTitle;
        this.matchReasons = matchReasons;
    }

    public boolean isDuplicateSuspected() {
        return duplicateSuspected;
    }

    public void setDuplicateSuspected(boolean duplicateSuspected) {
        this.duplicateSuspected = duplicateSuspected;
    }

    public Double getHighestScore() {
        return highestScore;
    }

    public void setHighestScore(Double highestScore) {
        this.highestScore = highestScore;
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

    public String getMatchReasons() {
        return matchReasons;
    }

    public void setMatchReasons(String matchReasons) {
        this.matchReasons = matchReasons;
    }
}
