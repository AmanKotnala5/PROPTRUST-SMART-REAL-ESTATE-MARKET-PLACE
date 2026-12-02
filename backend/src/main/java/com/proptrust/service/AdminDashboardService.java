package com.proptrust.service;

import com.proptrust.dto.AdminDashboardStatsDto;
import com.proptrust.dto.PropertyResponseDto;
import com.proptrust.dto.UserSummaryDto;

import java.util.List;

public interface AdminDashboardService {
    AdminDashboardStatsDto getDashboardStatistics();
    List<UserSummaryDto> getAllUsers();
    void toggleUserStatus(Long userId, boolean active);
    List<PropertyResponseDto> getAllPropertiesForAdmin();
}
