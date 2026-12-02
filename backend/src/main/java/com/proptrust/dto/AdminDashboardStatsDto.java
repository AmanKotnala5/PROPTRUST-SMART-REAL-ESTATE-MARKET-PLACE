package com.proptrust.dto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminDashboardStatsDto {

    private long totalUsers;
    private long totalOwners;
    private long totalBuyers;
    private long totalTenants;

    private long totalProperties;
    private long totalVerifiedProperties;
    private long totalPendingVerifications;
    private long totalRejectedProperties;
    private long totalExpiredProperties;
    private long totalDuplicateAlerts;

    // Chart.js data maps
    private Map<String, Long> propertiesByCategory = new HashMap<>();
    private Map<String, Long> propertiesByVerification = new HashMap<>();
    private Map<String, Long> usersByRole = new HashMap<>();

    // Recent items
    private List<UserSummaryDto> recentUsers;
    private List<PropertyResponseDto> recentProperties;

    public AdminDashboardStatsDto() {}

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalOwners() {
        return totalOwners;
    }

    public void setTotalOwners(long totalOwners) {
        this.totalOwners = totalOwners;
    }

    public long getTotalBuyers() {
        return totalBuyers;
    }

    public void setTotalBuyers(long totalBuyers) {
        this.totalBuyers = totalBuyers;
    }

    public long getTotalTenants() {
        return totalTenants;
    }

    public void setTotalTenants(long totalTenants) {
        this.totalTenants = totalTenants;
    }

    public long getTotalProperties() {
        return totalProperties;
    }

    public void setTotalProperties(long totalProperties) {
        this.totalProperties = totalProperties;
    }

    public long getTotalVerifiedProperties() {
        return totalVerifiedProperties;
    }

    public void setTotalVerifiedProperties(long totalVerifiedProperties) {
        this.totalVerifiedProperties = totalVerifiedProperties;
    }

    public long getTotalPendingVerifications() {
        return totalPendingVerifications;
    }

    public void setTotalPendingVerifications(long totalPendingVerifications) {
        this.totalPendingVerifications = totalPendingVerifications;
    }

    public long getTotalRejectedProperties() {
        return totalRejectedProperties;
    }

    public void setTotalRejectedProperties(long totalRejectedProperties) {
        this.totalRejectedProperties = totalRejectedProperties;
    }

    public long getTotalExpiredProperties() {
        return totalExpiredProperties;
    }

    public void setTotalExpiredProperties(long totalExpiredProperties) {
        this.totalExpiredProperties = totalExpiredProperties;
    }

    public long getTotalDuplicateAlerts() {
        return totalDuplicateAlerts;
    }

    public void setTotalDuplicateAlerts(long totalDuplicateAlerts) {
        this.totalDuplicateAlerts = totalDuplicateAlerts;
    }

    public Map<String, Long> getPropertiesByCategory() {
        return propertiesByCategory;
    }

    public void setPropertiesByCategory(Map<String, Long> propertiesByCategory) {
        this.propertiesByCategory = propertiesByCategory;
    }

    public Map<String, Long> getPropertiesByVerification() {
        return propertiesByVerification;
    }

    public void setPropertiesByVerification(Map<String, Long> propertiesByVerification) {
        this.propertiesByVerification = propertiesByVerification;
    }

    public Map<String, Long> getUsersByRole() {
        return usersByRole;
    }

    public void setUsersByRole(Map<String, Long> usersByRole) {
        this.usersByRole = usersByRole;
    }

    public List<UserSummaryDto> getRecentUsers() {
        return recentUsers;
    }

    public void setRecentUsers(List<UserSummaryDto> recentUsers) {
        this.recentUsers = recentUsers;
    }

    public List<PropertyResponseDto> getRecentProperties() {
        return recentProperties;
    }

    public void setRecentProperties(List<PropertyResponseDto> recentProperties) {
        this.recentProperties = recentProperties;
    }
}
