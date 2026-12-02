package com.proptrust.service.impl;

import com.proptrust.dto.AdminDashboardStatsDto;
import com.proptrust.dto.PropertyResponseDto;
import com.proptrust.dto.UserSummaryDto;
import com.proptrust.entity.*;
import com.proptrust.exception.ResourceNotFoundException;
import com.proptrust.repository.*;
import com.proptrust.service.AdminDashboardService;
import com.proptrust.service.PropertyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final PropertyRepository propertyRepository;
    private final PropertyVerificationRepository verificationRepository;
    private final DuplicateFlagRepository duplicateFlagRepository;
    private final PropertyService propertyService;

    public AdminDashboardServiceImpl(UserRepository userRepository,
                                     PropertyRepository propertyRepository,
                                     PropertyVerificationRepository verificationRepository,
                                     DuplicateFlagRepository duplicateFlagRepository,
                                     PropertyService propertyService) {
        this.userRepository = userRepository;
        this.propertyRepository = propertyRepository;
        this.verificationRepository = verificationRepository;
        this.duplicateFlagRepository = duplicateFlagRepository;
        this.propertyService = propertyService;
    }

    @Override
    @Transactional(readOnly = true)
    public AdminDashboardStatsDto getDashboardStatistics() {
        AdminDashboardStatsDto stats = new AdminDashboardStatsDto();

        // User statistics
        stats.setTotalUsers(userRepository.count());
        stats.setTotalOwners(userRepository.countByRole(Role.OWNER));
        stats.setTotalBuyers(userRepository.countByRole(Role.BUYER));
        stats.setTotalTenants(userRepository.countByRole(Role.TENANT));

        // Property statistics
        stats.setTotalProperties(propertyRepository.count());
        stats.setTotalVerifiedProperties(propertyRepository.countVerifiedProperties());
        stats.setTotalPendingVerifications(verificationRepository.countByVerificationStatus(VerificationStatus.PENDING_VERIFICATION));
        stats.setTotalRejectedProperties(verificationRepository.countByVerificationStatus(VerificationStatus.REJECTED));
        stats.setTotalExpiredProperties(propertyRepository.countByAvailabilityStatus(AvailabilityStatus.EXPIRED));
        stats.setTotalDuplicateAlerts(duplicateFlagRepository.countByStatus(DuplicateStatus.PENDING_REVIEW));

        // Category breakdown for Chart.js
        Map<String, Long> categoryMap = new HashMap<>();
        categoryMap.put("Sale", propertyRepository.countByCategory(PropertyCategory.SALE));
        categoryMap.put("Rent", propertyRepository.countByCategory(PropertyCategory.RENT));
        categoryMap.put("PG / Co-Living", propertyRepository.countByCategory(PropertyCategory.PG));
        stats.setPropertiesByCategory(categoryMap);

        // Verification breakdown for Chart.js
        Map<String, Long> verMap = new HashMap<>();
        verMap.put("Verified", verificationRepository.countByVerificationStatus(VerificationStatus.VERIFIED));
        verMap.put("Pending Review", verificationRepository.countByVerificationStatus(VerificationStatus.PENDING_VERIFICATION));
        verMap.put("Under Review", verificationRepository.countByVerificationStatus(VerificationStatus.UNDER_REVIEW));
        verMap.put("Rejected", verificationRepository.countByVerificationStatus(VerificationStatus.REJECTED));
        stats.setPropertiesByVerification(verMap);

        // Users by role for Chart.js
        Map<String, Long> roleMap = new HashMap<>();
        roleMap.put("Buyers", stats.getTotalBuyers());
        roleMap.put("Tenants", stats.getTotalTenants());
        roleMap.put("Owners", stats.getTotalOwners());
        roleMap.put("Admins", userRepository.countByRole(Role.ADMIN));
        stats.setUsersByRole(roleMap);

        // Recent users
        List<User> recentUsers = userRepository.findTop10ByOrderByCreatedAtDesc();
        List<UserSummaryDto> userDtos = recentUsers.stream().map(u -> {
            UserSummaryDto dto = new UserSummaryDto();
            dto.setId(u.getId());
            dto.setFullName(u.getFullName());
            dto.setEmail(u.getEmail());
            dto.setPhone(u.getPhone());
            dto.setRole(u.getRole());
            dto.setActive(u.isActive());
            dto.setCreatedAt(u.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
        stats.setRecentUsers(userDtos);

        // Recent properties
        List<Property> recentProps = propertyRepository.findTop10ByOrderByCreatedAtDesc();
        stats.setRecentProperties(recentProps.stream().map(propertyService::mapToResponseDto).collect(Collectors.toList()));

        return stats;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserSummaryDto> getAllUsers() {
        return userRepository.findAll().stream().map(u -> {
            UserSummaryDto dto = new UserSummaryDto();
            dto.setId(u.getId());
            dto.setFullName(u.getFullName());
            dto.setEmail(u.getEmail());
            dto.setPhone(u.getPhone());
            dto.setRole(u.getRole());
            dto.setActive(u.isActive());
            dto.setCreatedAt(u.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void toggleUserStatus(Long userId, boolean active) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        user.setActive(active);
        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponseDto> getAllPropertiesForAdmin() {
        return propertyRepository.findAll().stream()
                .map(propertyService::mapToResponseDto)
                .collect(Collectors.toList());
    }
}
