package com.proptrust.service;

import com.proptrust.dto.AuthRequest;
import com.proptrust.dto.AuthResponse;
import com.proptrust.dto.RegisterRequest;
import com.proptrust.dto.UserSummaryDto;
import com.proptrust.entity.User;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
    User getCurrentAuthenticatedUser();
    UserSummaryDto getCurrentUserProfile();
}
